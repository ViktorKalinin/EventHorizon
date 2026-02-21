package com.example.event.eventhorizon.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.ZonedDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskCommentDto {
    private Long commentId;

    @NotNull
    private Long taskId;

    @NotNull
    private Long authorId;

    @NotBlank
    private String commentText;

    private ZonedDateTime createdAt;
}
