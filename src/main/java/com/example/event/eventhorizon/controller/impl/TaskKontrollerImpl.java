package com.example.event.eventhorizon.controller.impl;

import com.example.event.eventhorizon.controller.TaskController;
import com.example.event.eventhorizon.model.dto.*;
import com.example.event.eventhorizon.service.TaskAttachmentService;
import com.example.event.eventhorizon.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/tasks")
public class TaskKontrollerImpl implements TaskController {

    private final TaskService taskService;
    private final TaskAttachmentService taskAttachmentService;

    @Override
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskDto createTask(@Valid @RequestBody TaskDto taskDto) {
        return taskService.createTask(taskDto);
    }

    @Override
    @PutMapping("/{taskId}")
    public TaskDto updateTask(@PathVariable Long taskId, @Valid @RequestBody TaskDto taskDto) {
        return taskService.updateTask(taskId, taskDto);
    }

    @Override
    @PatchMapping("/{taskId}/transition")
    public TaskDto transitionStatus(@PathVariable Long taskId,
                                    @RequestParam String status,
                                    @RequestParam Long actorId,
                                    @RequestParam(required = false) Long expectedVersion) {
        return taskService.transitionStatus(taskId, status, actorId, expectedVersion);
    }

    @Override
    @GetMapping("/{taskId}")
    public TaskDto getTask(@PathVariable Long taskId) {
        return taskService.getTaskById(taskId);
    }

    @Override
    @DeleteMapping("/{taskId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable Long taskId, @RequestParam Long actorId) {
        taskService.deleteTask(taskId, actorId);
    }

    @Override
    @GetMapping
    public Page<TaskDto> findTasks(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long assigneeId,
            @RequestParam(required = false) LocalDateTime deadlineFrom,
            @RequestParam(required = false) LocalDateTime deadlineTo,
            @RequestParam(required = false) Long projectId,
            @RequestParam(required = false) Long sprintId,
            @RequestParam(required = false) String priority,
            @RequestParam(required = false) Boolean onlyUncompleted,
            Pageable pageable) {

        TaskFilterDto filter = TaskFilterDto.builder()
                .status(status)
                .assigneeId(assigneeId)
                .deadlineFrom(deadlineFrom)
                .deadlineTo(deadlineTo)
                .projectId(projectId)
                .sprintId(sprintId)
                .priority(priority)
                .onlyUncompleted(onlyUncompleted)
                .page(pageable.getPageNumber())
                .size(pageable.getPageSize())
                .build();

        return taskService.findTasks(filter);
    }

    @Override
    @PostMapping("/{taskId}/comments")
    @ResponseStatus(HttpStatus.CREATED)
    public TaskCommentDto addComment(@PathVariable Long taskId, @Valid @RequestBody TaskCommentDto commentDto) {
        commentDto.setTaskId(taskId);
        return taskService.addComment(commentDto);
    }

    @Override
    @GetMapping("/{taskId}/comments")
    public Page<TaskCommentDto> getComments(@PathVariable Long taskId, Pageable pageable) {
        return taskService.getTaskComments(taskId, pageable);
    }

    @Override
    @GetMapping("/{taskId}/audit")
    public Page<TaskAuditLogDto> getAudit(@PathVariable Long taskId, Pageable pageable) {
        return taskService.getTaskAuditLog(taskId, pageable);
    }

    @Override
    @PostMapping("/{taskId}/attachments")
    @ResponseStatus(HttpStatus.CREATED)
    public TaskAttachmentDto uploadAttachment(@PathVariable Long taskId, @Valid @RequestBody TaskAttachmentDto dto) {
        dto.setTaskId(taskId);
        return taskAttachmentService.uploadMetadata(dto);
    }

    @Override
    @GetMapping("/{taskId}/attachments")
    public Page<TaskAttachmentDto> getAttachments(@PathVariable Long taskId, Pageable pageable) {
        return taskAttachmentService.getTaskAttachments(taskId, pageable);
    }
}
