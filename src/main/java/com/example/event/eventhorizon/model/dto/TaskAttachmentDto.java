package com.example.event.eventhorizon.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.ZonedDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Task attachment metadata")
public class TaskAttachmentDto {
    private Long attachmentId;

    @NotNull
    private Long taskId;

    @NotNull
    private Long uploadedBy;

    @NotBlank
    private String fileName;

    private String contentType;

    @NotNull
    private Long sizeBytes;

    private String storageKey;

    private String storageUrl;

    private ZonedDateTime createdAt;
}
