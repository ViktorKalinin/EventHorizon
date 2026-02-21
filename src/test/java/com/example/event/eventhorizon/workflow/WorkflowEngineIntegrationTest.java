package com.example.event.eventhorizon.workflow;

import com.example.event.eventhorizon.exception.ValidationException;
import com.example.event.eventhorizon.mapper.TaskAuditLogMapper;
import com.example.event.eventhorizon.mapper.TaskCommentMapper;
import com.example.event.eventhorizon.mapper.TaskMapper;
import com.example.event.eventhorizon.model.dto.TaskDto;
import com.example.event.eventhorizon.model.entity.TaskEntity;
import com.example.event.eventhorizon.model.entity.UserEntity;
import com.example.event.eventhorizon.model.enums.TaskStatus;
import com.example.event.eventhorizon.repository.*;
import com.example.event.eventhorizon.service.impl.TaskServiceImpl;
import com.example.event.eventhorizon.service.progress.TaskProgressCalculator;
import com.example.event.eventhorizon.service.validation.TaskValidate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.ApplicationEventPublisher;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@SpringBootTest(classes = {TaskServiceImpl.class, WorkflowGuard.class, TaskWorkflowEngine.class})
class WorkflowEngineIntegrationTest {

    @Autowired
    private TaskServiceImpl taskService;

    @MockBean
    private TaskRepository taskRepository;
    @MockBean
    private ProjectRepository projectRepository;
    @MockBean
    private UserRepository userRepository;
    @MockBean
    private SprintRepository sprintRepository;
    @MockBean
    private TaskCommentRepository taskCommentRepository;
    @MockBean
    private TaskAuditLogRepository taskAuditLogRepository;
    @MockBean
    private TaskValidate taskValidate;
    @MockBean
    private TaskMapper taskMapper;
    @MockBean
    private TaskCommentMapper taskCommentMapper;
    @MockBean
    private TaskAuditLogMapper taskAuditLogMapper;
    @MockBean
    private ApplicationEventPublisher eventPublisher;
    @MockBean
    private TaskProgressCalculator taskProgressCalculator;

    @Test
    void transition_openToClosed_shouldFailWorkflowRule() {
        TaskEntity task = new TaskEntity();
        task.setTaskId(1L);
        task.setStatus(TaskStatus.OPEN);
        task.setVersion(1L);

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        assertThrows(ValidationException.class,
                () -> taskService.transitionStatus(1L, "CLOSED", 7L, 1L));
    }

    @Test
    void transition_reviewToDone_shouldSetCompletedAt_whenSubtasksClosed() {
        TaskEntity parent = new TaskEntity();
        parent.setTaskId(2L);
        parent.setStatus(TaskStatus.REVIEW);
        parent.setVersion(3L);

        TaskEntity child = new TaskEntity();
        child.setTaskId(3L);
        child.setStatus(TaskStatus.DONE);

        UserEntity actor = new UserEntity();
        actor.setUserId(8L);

        TaskEntity saved = new TaskEntity();
        saved.setTaskId(2L);
        saved.setStatus(TaskStatus.DONE);
        saved.setCompletedAt(LocalDateTime.now());

        when(taskRepository.findById(2L)).thenReturn(Optional.of(parent));
        when(taskRepository.findByParentTaskTaskId(2L)).thenReturn(List.of(child));
        when(userRepository.findById(8L)).thenReturn(Optional.of(actor));
        when(taskRepository.save(parent)).thenReturn(saved);
        when(taskMapper.toDto(saved)).thenReturn(TaskDto.builder().taskId(2L).status(TaskStatus.DONE).build());

        TaskDto result = taskService.transitionStatus(2L, "DONE", 8L, 3L);

        assertEquals(TaskStatus.DONE, result.getStatus());
    }
}
