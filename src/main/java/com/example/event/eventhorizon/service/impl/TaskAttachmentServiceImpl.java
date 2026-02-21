package com.example.event.eventhorizon.service.impl;

import com.example.event.eventhorizon.event.TaskChangedEvent;
import com.example.event.eventhorizon.exception.EntityNotFoundException;
import com.example.event.eventhorizon.mapper.TaskAttachmentMapper;
import com.example.event.eventhorizon.model.dto.TaskAttachmentDto;
import com.example.event.eventhorizon.model.entity.TaskAttachmentEntity;
import com.example.event.eventhorizon.model.entity.TaskAuditLogEntity;
import com.example.event.eventhorizon.model.entity.TaskEntity;
import com.example.event.eventhorizon.model.entity.UserEntity;
import com.example.event.eventhorizon.model.enums.AuditActionType;
import com.example.event.eventhorizon.repository.TaskAttachmentRepository;
import com.example.event.eventhorizon.repository.TaskAuditLogRepository;
import com.example.event.eventhorizon.repository.TaskRepository;
import com.example.event.eventhorizon.repository.UserRepository;
import com.example.event.eventhorizon.service.TaskAttachmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZonedDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskAttachmentServiceImpl implements TaskAttachmentService {

    private final TaskAttachmentRepository taskAttachmentRepository;
    private final TaskAuditLogRepository taskAuditLogRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final TaskAttachmentMapper taskAttachmentMapper;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional
    public TaskAttachmentDto uploadMetadata(TaskAttachmentDto dto) {
        TaskEntity task = taskRepository.findById(dto.getTaskId())
                .orElseThrow(() -> new EntityNotFoundException("Task not found by id: " + dto.getTaskId()));
        UserEntity user = userRepository.findById(dto.getUploadedBy())
                .orElseThrow(() -> new EntityNotFoundException("User not found by id: " + dto.getUploadedBy()));

        TaskAttachmentEntity entity = taskAttachmentMapper.toEntity(dto);
        entity.setTask(task);
        entity.setUploadedBy(user);
        entity.setCreatedAt(ZonedDateTime.now());

        String storageKey = "mock-s3/tasks/" + task.getTaskId() + "/" + UUID.randomUUID() + "-" + dto.getFileName();
        entity.setStorageKey(storageKey);
        entity.setStorageUrl("https://mock-s3.local/" + storageKey);

        TaskAttachmentEntity saved = taskAttachmentRepository.save(entity);

        TaskAuditLogEntity audit = new TaskAuditLogEntity();
        audit.setTask(task);
        audit.setAuthor(user);
        audit.setActionType(AuditActionType.ATTACHMENT_ADDED);
        audit.setFieldName("attachment");
        audit.setOldValue(null);
        audit.setNewValue(saved.getStorageKey());
        audit.setCreatedAt(ZonedDateTime.now());
        taskAuditLogRepository.save(audit);

        eventPublisher.publishEvent(new TaskChangedEvent(task.getTaskId(), user.getUserId(),
                task.getStatus(), task.getStatus(), "ATTACHMENT_ADDED", ZonedDateTime.now()));

        return taskAttachmentMapper.toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TaskAttachmentDto> getTaskAttachments(Long taskId, Pageable pageable) {
        return taskAttachmentRepository.findByTaskTaskId(taskId, pageable).map(taskAttachmentMapper::toDto);
    }
}
