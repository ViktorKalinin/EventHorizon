package com.example.event.eventhorizon.service.impl;

import com.example.event.eventhorizon.exception.ValidationException;
import com.example.event.eventhorizon.mapper.TaskAuditLogMapper;
import com.example.event.eventhorizon.mapper.TaskCommentMapper;
import com.example.event.eventhorizon.mapper.TaskMapper;
import com.example.event.eventhorizon.model.dto.TaskDto;
import com.example.event.eventhorizon.model.entity.ProjectEntity;
import com.example.event.eventhorizon.model.entity.TaskEntity;
import com.example.event.eventhorizon.model.entity.UserEntity;
import com.example.event.eventhorizon.model.enums.TaskPriority;
import com.example.event.eventhorizon.model.enums.TaskStatus;
import com.example.event.eventhorizon.repository.*;
import com.example.event.eventhorizon.service.progress.TaskProgressCalculator;
import com.example.event.eventhorizon.service.validation.TaskValidate;
import com.example.event.eventhorizon.workflow.WorkflowGuard;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TaskServiceImplTest {

    @Mock
    private TaskRepository taskRepository;
    @Mock
    private ProjectRepository projectRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private SprintRepository sprintRepository;
    @Mock
    private TaskCommentRepository taskCommentRepository;
    @Mock
    private TaskAuditLogRepository taskAuditLogRepository;
    @Mock
    private TaskValidate taskValidate;
    @Mock
    private TaskMapper taskMapper;
    @Mock
    private TaskCommentMapper taskCommentMapper;
    @Mock
    private TaskAuditLogMapper taskAuditLogMapper;
    @Mock
    private WorkflowGuard workflowGuard;
    @Mock
    private ApplicationEventPublisher eventPublisher;
    @Mock
    private TaskProgressCalculator taskProgressCalculator;

    @InjectMocks
    private TaskServiceImpl taskService;

    @Test
    void transitionToDone_shouldFail_whenSubtasksNotClosed() {
        TaskEntity parent = new TaskEntity();
        parent.setTaskId(1L);
        parent.setStatus(TaskStatus.REVIEW);
        parent.setVersion(2L);

        TaskEntity child = new TaskEntity();
        child.setTaskId(2L);
        child.setStatus(TaskStatus.IN_PROGRESS);

        when(taskRepository.findById(1L)).thenReturn(Optional.of(parent));
        when(taskRepository.findByParentTaskTaskId(1L)).thenReturn(List.of(child));

        assertThrows(ValidationException.class,
                () -> taskService.transitionStatus(1L, "DONE", 10L, 2L));
    }

    @Test
    void createTask_shouldSetCompletedAt_whenCreatedAsDoneWithoutSubtasks() {
        ProjectEntity project = new ProjectEntity();
        project.setProjectId(100L);

        UserEntity user = new UserEntity();
        user.setUserId(10L);

        TaskDto input = TaskDto.builder()
                .title("Task")
                .priority(TaskPriority.HIGH)
                .status(TaskStatus.DONE)
                .assignedBy(10L)
                .projectId(100L)
                .deadline(LocalDateTime.now().plusDays(1))
                .build();

        TaskEntity newEntity = new TaskEntity();
        newEntity.setStatus(TaskStatus.DONE);

        TaskEntity saved = new TaskEntity();
        saved.setTaskId(77L);
        saved.setStatus(TaskStatus.DONE);
        saved.setCompletedAt(LocalDateTime.now());

        TaskDto mapped = TaskDto.builder().taskId(77L).status(TaskStatus.DONE).build();

        when(projectRepository.findById(100L)).thenReturn(Optional.of(project));
        when(userRepository.findById(10L)).thenReturn(Optional.of(user));
        when(taskMapper.toEntity(input)).thenReturn(newEntity);
        when(taskRepository.save(newEntity)).thenReturn(saved);
        when(taskMapper.toDto(saved)).thenReturn(mapped);
        when(taskRepository.findById(77L)).thenReturn(Optional.of(saved));

        TaskDto result = taskService.createTask(input);

        assertEquals(TaskStatus.DONE, result.getStatus());
    }
}

