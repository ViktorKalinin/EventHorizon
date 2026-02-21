package com.example.event.eventhorizon.model.dto;

import com.example.event.eventhorizon.model.enums.AuditActionType;
import lombok.*;

import java.time.ZonedDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskAuditLogDto {
    private Long auditId;
    private Long taskId;
    private Long authorId;
    private AuditActionType actionType;
    private String fieldName;
    private String oldValue;
    private String newValue;
    private ZonedDateTime createdAt;
}
