package com.example.event.eventhorizon.model.dto;

import com.example.event.eventhorizon.model.enums.TaskPriority;
import com.example.event.eventhorizon.model.enums.TaskStatus;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Getter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class TaskDto {

    @Schema(description = "Заголовок проекта", example = "Бизнес модель данных", required = true)
    private String title;

    private String description;

    private TaskPriority priority;

    private TaskStatus status;

    private Long assignedBy;

    private ProjectDto project;
}
