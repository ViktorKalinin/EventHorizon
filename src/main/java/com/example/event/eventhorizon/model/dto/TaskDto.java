package com.example.event.eventhorizon.model.dto;

import com.example.event.eventhorizon.model.enums.TaskPriority;
import com.example.event.eventhorizon.model.enums.TaskStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Task DTO")
public class TaskDto {

    private Long taskId;

    @NotBlank
    private String title;

    private String description;

    @NotNull
    private TaskPriority priority;

    @NotNull
    private TaskStatus status;

    private LocalDateTime deadline;

    private LocalDateTime completedAt;

    @NotNull
    private Long assignedBy;

    private Long assignedTo;

    @NotNull
    private Long projectId;

    private Long sprintId;

    private Long parentTaskId;

    private Integer storyPoints;

    private Integer progressPercent;

    private Long version;
}
