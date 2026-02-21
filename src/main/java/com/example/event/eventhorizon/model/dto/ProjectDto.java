package com.example.event.eventhorizon.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectDto {

    private Long projectId;

    @NotBlank
    private String projectName;

    private String description;

    private Set<TaskDto> tasks;

    private Boolean isArchived;
}
