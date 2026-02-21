package com.example.event.eventhorizon.service;

import com.example.event.eventhorizon.model.dto.TaskAttachmentDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TaskAttachmentService {
    TaskAttachmentDto uploadMetadata(TaskAttachmentDto dto);

    Page<TaskAttachmentDto> getTaskAttachments(Long taskId, Pageable pageable);
}
