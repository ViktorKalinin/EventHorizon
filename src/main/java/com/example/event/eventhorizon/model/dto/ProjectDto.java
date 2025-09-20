package com.example.event.eventhorizon.model.dto;

import com.example.event.eventhorizon.model.entity.TaskEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.Set;

@Getter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectDto {

    private Long projectId;

    @NotNull
    private String projectName;

    private String description;

    private Set<TaskDto> tasks;

    private Boolean isArchived;
}
