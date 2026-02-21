package com.example.event.eventhorizon.service.impl;

import com.example.event.eventhorizon.event.TaskChangedEvent;
import com.example.event.eventhorizon.exception.EntityNotFoundException;
import com.example.event.eventhorizon.exception.ValidationException;
import com.example.event.eventhorizon.mapper.TaskAuditLogMapper;
import com.example.event.eventhorizon.mapper.TaskCommentMapper;
import com.example.event.eventhorizon.mapper.TaskMapper;
import com.example.event.eventhorizon.model.dto.TaskAuditLogDto;
import com.example.event.eventhorizon.model.dto.TaskCommentDto;
import com.example.event.eventhorizon.model.dto.TaskDto;
import com.example.event.eventhorizon.model.dto.TaskFilterDto;
import com.example.event.eventhorizon.model.entity.*;
import com.example.event.eventhorizon.model.enums.AuditActionType;
import com.example.event.eventhorizon.model.enums.TaskStatus;
import com.example.event.eventhorizon.model.valueobject.CreateData;
import com.example.event.eventhorizon.model.valueobject.UpdateData;
import com.example.event.eventhorizon.repository.*;
import com.example.event.eventhorizon.service.TaskService;
import com.example.event.eventhorizon.service.progress.TaskProgressCalculator;
import com.example.event.eventhorizon.service.validation.TaskValidate;
import com.example.event.eventhorizon.specification.TaskSpecifications;
import com.example.event.eventhorizon.workflow.WorkflowGuard;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final SprintRepository sprintRepository;
    private final TaskCommentRepository taskCommentRepository;
    private final TaskAuditLogRepository taskAuditLogRepository;
    private final TaskValidate taskValidate;
    private final TaskMapper taskMapper;
    private final TaskCommentMapper taskCommentMapper;
    private final TaskAuditLogMapper taskAuditLogMapper;
    private final WorkflowGuard workflowGuard;
    private final ApplicationEventPublisher eventPublisher;
    private final TaskProgressCalculator taskProgressCalculator;

    @Override
    @Transactional
    public TaskDto createTask(TaskDto taskDto) {
        taskValidate.validate(taskDto);

        ProjectEntity project = findProject(taskDto.getProjectId());
        UserEntity reporter = findUser(taskDto.getAssignedBy());
        UserEntity assignee = findUserIfPresent(taskDto.getAssignedTo());
        SprintEntity sprint = findSprintIfPresent(taskDto.getSprintId());
        TaskEntity parent = taskDto.getParentTaskId() == null ? null : findTask(taskDto.getParentTaskId());
        if (parent != null && !parent.getProject().getProjectId().equals(taskDto.getProjectId())) {
            throw new ValidationException("Parent task must belong to the same project");
        }

        TaskEntity entity = taskMapper.toEntity(taskDto);
        entity.setProject(project);
        entity.setAssignedBy(reporter);
        entity.setAssignedTo(assignee);
        entity.setSprint(sprint);
        entity.setParentTask(parent);
        entity.setDeleted(Boolean.FALSE);
        entity.setCreateData(new CreateData(reporter.getUserId(), ZonedDateTime.now()));
        entity.setUpdateData(new UpdateData(reporter.getUserId(), ZonedDateTime.now()));

        if (entity.getStatus() == TaskStatus.DONE) {
            ensureAllSubtasksDone(entity);
            entity.setCompletedAt(LocalDateTime.now());
        }

        TaskEntity saved = taskRepository.save(entity);
        createAudit(saved, reporter, AuditActionType.CREATED, "task", null, "Task created");

        publishTaskEvent(saved.getTaskId(), reporter.getUserId(), null, saved.getStatus(), "TASK_CREATED");

        TaskDto dto = taskMapper.toDto(saved);
        dto.setProgressPercent(calculateTaskProgress(saved.getTaskId()));
        return dto;
    }

    @Override
    @Transactional
    public TaskDto updateTask(Long taskId, TaskDto updatedTaskDto) {
        taskValidate.validate(updatedTaskDto);

        TaskEntity existing = findTask(taskId);
        checkVersion(existing, updatedTaskDto.getVersion());

        UserEntity actor = findUser(updatedTaskDto.getAssignedBy());
        UserEntity newAssignee = findUserIfPresent(updatedTaskDto.getAssignedTo());
        SprintEntity sprint = findSprintIfPresent(updatedTaskDto.getSprintId());
        TaskEntity parent = updatedTaskDto.getParentTaskId() == null ? null : findTask(updatedTaskDto.getParentTaskId());
        assertNoCycle(existing, parent);
        if (parent != null && !parent.getProject().getProjectId().equals(updatedTaskDto.getProjectId())) {
            throw new ValidationException("Parent task must belong to the same project");
        }

        TaskStatus oldStatus = existing.getStatus();
        TaskStatus newStatus = updatedTaskDto.getStatus();

        if (oldStatus != newStatus) {
            workflowGuard.validateTransition(oldStatus, newStatus);
            createAudit(existing, actor, AuditActionType.STATUS_CHANGED, "status", oldStatus.name(), newStatus.name());
            if (newStatus == TaskStatus.DONE) {
                ensureAllSubtasksDone(existing);
                existing.setCompletedAt(LocalDateTime.now());
            } else {
                existing.setCompletedAt(null);
            }
        }

        existing.setTitle(updatedTaskDto.getTitle());
        existing.setDescription(updatedTaskDto.getDescription());
        existing.setPriority(updatedTaskDto.getPriority());
        existing.setStatus(newStatus);
        existing.setDeadline(updatedTaskDto.getDeadline());
        existing.setAssignedBy(actor);
        existing.setAssignedTo(newAssignee);
        existing.setProject(findProject(updatedTaskDto.getProjectId()));
        existing.setSprint(sprint);
        existing.setParentTask(parent);
        existing.setStoryPoints(updatedTaskDto.getStoryPoints());
        existing.setUpdateData(new UpdateData(actor.getUserId(), ZonedDateTime.now()));

        TaskEntity saved = taskRepository.save(existing);
        createAudit(saved, actor, AuditActionType.UPDATED, "task", null, "Task updated");

        publishTaskEvent(saved.getTaskId(), actor.getUserId(), oldStatus, saved.getStatus(), "TASK_UPDATED");

        TaskDto dto = taskMapper.toDto(saved);
        dto.setProgressPercent(calculateTaskProgress(saved.getTaskId()));
        return dto;
    }

    @Override
    @Transactional
    public TaskDto transitionStatus(Long taskId, String newStatus, Long actorId, Long expectedVersion) {
        TaskEntity task = findTask(taskId);
        checkVersion(task, expectedVersion);

        TaskStatus targetStatus = TaskStatus.valueOf(newStatus.toUpperCase());
        TaskStatus previousStatus = task.getStatus();
        workflowGuard.validateTransition(previousStatus, targetStatus);

        if (targetStatus == TaskStatus.DONE) {
            ensureAllSubtasksDone(task);
            task.setCompletedAt(LocalDateTime.now());
        }

        if (targetStatus != TaskStatus.DONE) {
            task.setCompletedAt(null);
        }

        UserEntity actor = findUser(actorId);
        task.setStatus(targetStatus);
        task.setUpdateData(new UpdateData(actorId, ZonedDateTime.now()));

        TaskEntity saved = taskRepository.save(task);
        createAudit(saved, actor, AuditActionType.STATUS_CHANGED, "status", previousStatus.name(), targetStatus.name());
        publishTaskEvent(saved.getTaskId(), actorId, previousStatus, targetStatus, "STATUS_TRANSITIONED");

        TaskDto dto = taskMapper.toDto(saved);
        dto.setProgressPercent(calculateTaskProgress(saved.getTaskId()));
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable(cacheNames = "tasks", key = "#taskId")
    public TaskDto getTaskById(long taskId) {
        TaskEntity task = findTask(taskId);
        TaskDto dto = taskMapper.toDto(task);
        dto.setProgressPercent(calculateTaskProgress(taskId));
        return dto;
    }

    @Override
    @Transactional
    @CacheEvict(cacheNames = "tasks", key = "#taskId")
    public void deleteTask(Long taskId, Long actorId) {
        TaskEntity task = findTask(taskId);
        UserEntity actor = findUser(actorId);

        createAudit(task, actor, AuditActionType.DELETED, "task", "exists", "soft_deleted");
        publishTaskEvent(taskId, actorId, task.getStatus(), task.getStatus(), "TASK_DELETED");
        taskRepository.delete(task);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TaskDto> findTasks(TaskFilterDto filterDto) {
        Pageable pageable = PageRequest.of(filterDto.getPage(), filterDto.getSize());
        Page<TaskEntity> page = taskRepository.findAll(TaskSpecifications.byFilter(filterDto), pageable);

        Map<Long, List<TaskEntity>> projectTasksCache = new HashMap<>();
        return page.map(entity -> {
            List<TaskEntity> projectTasks = projectTasksCache.computeIfAbsent(
                    entity.getProject().getProjectId(),
                    taskRepository::findByProjectProjectId);

            TaskDto dto = taskMapper.toDto(entity);
            dto.setProgressPercent(taskProgressCalculator.calculateTaskProgress(entity.getTaskId(), projectTasks));
            return dto;
        });
    }

    @Override
    @Transactional
    public TaskCommentDto addComment(TaskCommentDto commentDto) {
        TaskEntity task = findTask(commentDto.getTaskId());
        UserEntity author = findUser(commentDto.getAuthorId());

        TaskCommentEntity entity = taskCommentMapper.toEntity(commentDto);
        entity.setTask(task);
        entity.setAuthor(author);
        entity.setCreatedAt(ZonedDateTime.now());

        TaskCommentEntity saved = taskCommentRepository.save(entity);
        createAudit(task, author, AuditActionType.COMMENT_ADDED, "comment", null, commentDto.getCommentText());
        publishTaskEvent(task.getTaskId(), author.getUserId(), task.getStatus(), task.getStatus(), "COMMENT_ADDED");

        return taskCommentMapper.toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TaskCommentDto> getTaskComments(Long taskId, Pageable pageable) {
        findTask(taskId);
        return taskCommentRepository.findByTaskTaskIdOrderByCreatedAtDesc(taskId, pageable).map(taskCommentMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TaskAuditLogDto> getTaskAuditLog(Long taskId, Pageable pageable) {
        findTask(taskId);
        return taskAuditLogRepository.findByTaskTaskIdOrderByCreatedAtDesc(taskId, pageable).map(taskAuditLogMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public int calculateTaskProgress(Long taskId) {
        TaskEntity task = findTask(taskId);
        if (task.getProject() == null || task.getProject().getProjectId() == null) {
            return task.getStatus() == TaskStatus.DONE || task.getStatus() == TaskStatus.CLOSED ? 100 : 0;
        }
        List<TaskEntity> projectTasks = taskRepository.findByProjectProjectId(task.getProject().getProjectId());
        return taskProgressCalculator.calculateTaskProgress(taskId, projectTasks);
    }

    private void ensureAllSubtasksDone(TaskEntity task) {
        if (task.getTaskId() == null) {
            return;
        }
        List<TaskEntity> subTasks = taskRepository.findByParentTaskTaskId(task.getTaskId());
        boolean allClosed = subTasks.stream().allMatch(subTask ->
                subTask.getStatus() == TaskStatus.DONE || subTask.getStatus() == TaskStatus.CLOSED);
        if (!allClosed) {
            throw new ValidationException("Cannot mark task as DONE: not all subtasks are closed");
        }
    }

    private ProjectEntity findProject(Long projectId) {
        return projectRepository.findById(projectId)
                .orElseThrow(() -> new EntityNotFoundException("Project not found by id: " + projectId));
    }

    private UserEntity findUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found by id: " + userId));
    }

    private SprintEntity findSprint(Long sprintId) {
        return sprintRepository.findById(sprintId)
                .orElseThrow(() -> new EntityNotFoundException("Sprint not found by id: " + sprintId));
    }

    private TaskEntity findTask(Long taskId) {
        return taskRepository.findById(taskId)
                .orElseThrow(() -> new EntityNotFoundException("Task not found by id: " + taskId));
    }

    private void checkVersion(TaskEntity existing, Long expectedVersion) {
        if (expectedVersion != null && !expectedVersion.equals(existing.getVersion())) {
            throw new ValidationException("Task was modified concurrently. Expected version="
                    + expectedVersion + ", actual=" + existing.getVersion());
        }
    }

    private void assertNoCycle(TaskEntity currentTask, TaskEntity parentCandidate) {
        if (parentCandidate == null) {
            return;
        }
        if (currentTask.getTaskId().equals(parentCandidate.getTaskId())) {
            throw new ValidationException("Task cannot be parent of itself");
        }

        TaskEntity cursor = parentCandidate;
        while (cursor != null) {
            if (cursor.getTaskId().equals(currentTask.getTaskId())) {
                throw new ValidationException("Circular parent-child hierarchy detected");
            }
            cursor = cursor.getParentTask();
        }
    }

    private void createAudit(TaskEntity task, UserEntity actor, AuditActionType actionType,
                             String fieldName, String oldValue, String newValue) {
        TaskAuditLogEntity audit = new TaskAuditLogEntity();
        audit.setTask(task);
        audit.setAuthor(actor);
        audit.setActionType(actionType);
        audit.setFieldName(fieldName);
        audit.setOldValue(oldValue);
        audit.setNewValue(newValue);
        audit.setCreatedAt(ZonedDateTime.now());
        taskAuditLogRepository.save(audit);
    }

    private void publishTaskEvent(Long taskId, Long actorId, TaskStatus oldStatus, TaskStatus newStatus, String action) {
        eventPublisher.publishEvent(new TaskChangedEvent(taskId, actorId, oldStatus, newStatus, action, ZonedDateTime.now()));
    }

    private UserEntity findUserIfPresent(Long userId) {
        return userId == null ? null : findUser(userId);
    }

    private SprintEntity findSprintIfPresent(Long sprintId) {
        return sprintId == null ? null : findSprint(sprintId);
    }
}

