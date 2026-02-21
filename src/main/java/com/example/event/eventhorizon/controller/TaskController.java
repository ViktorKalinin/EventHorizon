package com.example.event.eventhorizon.controller;

import com.example.event.eventhorizon.model.dto.TaskAttachmentDto;
import com.example.event.eventhorizon.model.dto.TaskAuditLogDto;
import com.example.event.eventhorizon.model.dto.TaskCommentDto;
import com.example.event.eventhorizon.model.dto.TaskDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;

@Tag(name = "Tasks")
public interface TaskController {
    @Operation(summary = "Create task")
    TaskDto createTask(@Valid @RequestBody TaskDto taskDto);

    @Operation(summary = "Update task")
    TaskDto updateTask(@PathVariable Long taskId, @Valid @RequestBody TaskDto taskDto);

    @Operation(summary = "Transition task status")
    TaskDto transitionStatus(@PathVariable Long taskId,
                             @RequestParam String status,
                             @RequestParam Long actorId,
                             @RequestParam(required = false) Long expectedVersion);

    @Operation(summary = "Get task by id")
    TaskDto getTask(@PathVariable Long taskId);

    @Operation(summary = "Soft delete task")
    void deleteTask(@PathVariable Long taskId, @RequestParam Long actorId);

    @Operation(summary = "Search tasks with filters")
    Page<TaskDto> findTasks(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long assigneeId,
            @RequestParam(required = false) LocalDateTime deadlineFrom,
            @RequestParam(required = false) LocalDateTime deadlineTo,
            @RequestParam(required = false) Long projectId,
            @RequestParam(required = false) Long sprintId,
            @RequestParam(required = false) String priority,
            @RequestParam(required = false) Boolean onlyUncompleted,
            Pageable pageable);

    @Operation(summary = "Add task comment")
    TaskCommentDto addComment(@PathVariable Long taskId, @Valid @RequestBody TaskCommentDto commentDto);

    @Operation(summary = "Get task comments page")
    Page<TaskCommentDto> getComments(@PathVariable Long taskId, Pageable pageable);

    @Operation(summary = "Get task audit page")
    Page<TaskAuditLogDto> getAudit(@PathVariable Long taskId, Pageable pageable);

    @Operation(summary = "Upload attachment metadata")
    TaskAttachmentDto uploadAttachment(@PathVariable Long taskId, @Valid @RequestBody TaskAttachmentDto dto);

    @Operation(summary = "Get attachment metadata page")
    Page<TaskAttachmentDto> getAttachments(@PathVariable Long taskId, Pageable pageable);
}
