package com.example.event.eventhorizon.service;

import com.example.event.eventhorizon.model.dto.TaskAuditLogDto;
import com.example.event.eventhorizon.model.dto.TaskCommentDto;
import com.example.event.eventhorizon.model.dto.TaskDto;
import com.example.event.eventhorizon.model.dto.TaskFilterDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TaskService {
    TaskDto createTask(TaskDto taskDto);

    TaskDto updateTask(Long taskId, TaskDto taskDto);

    TaskDto transitionStatus(Long taskId, String newStatus, Long actorId, Long expectedVersion);

    TaskDto getTaskById(long taskId);

    void deleteTask(Long taskId, Long actorId);

    Page<TaskDto> findTasks(TaskFilterDto filterDto);

    TaskCommentDto addComment(TaskCommentDto commentDto);

    Page<TaskCommentDto> getTaskComments(Long taskId, Pageable pageable);

    Page<TaskAuditLogDto> getTaskAuditLog(Long taskId, Pageable pageable);

    int calculateTaskProgress(Long taskId);
}
