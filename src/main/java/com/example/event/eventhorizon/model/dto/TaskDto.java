package com.example.event.eventhorizon.model.dto;

import com.example.event.eventhorizon.model.enums.TaskPriority;
import com.example.event.eventhorizon.model.enums.TaskStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class TaskDto {

    private Long taskId;

    @NotNull
    @Schema(description = "Заголовок задачи", example = "Разработать бизнес логику", required = true)
    private String title;

    @Schema(description = "Описание задачи", example = "Добавить поле ID", required = true)
    private String description;

    @NotNull
    @Schema(description = "Приоритет задачи", example = "Medium", required = true)
    private TaskPriority priority;

    @Schema(description = "Статус задачи", example = "Open", required = true)
    private TaskStatus status;

    @NotNull
    @Schema(description = "Кем создана", example = "", required = true)
    private Long assignedBy;

    @Schema(description = "На кого назначена", example = "", required = true)
    private Long assignedTo;

    private Long projectId;
}
