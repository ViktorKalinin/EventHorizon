package com.example.event.eventhorizon.controller;

import com.example.event.eventhorizon.model.dto.ProjectDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@Tag(name = "Projects")
public interface ProjectController {
    @Operation(summary = "Create project")
    ProjectDto createProject(@Valid @RequestBody ProjectDto projectDto);

    @Operation(summary = "Update project")
    ProjectDto updateProject(@PathVariable Long projectId, @Valid @RequestBody ProjectDto projectDto);

    @Operation(summary = "Get project by id")
    ProjectDto getProject(@PathVariable Long projectId);

    @Operation(summary = "Get projects page")
    Page<ProjectDto> getAllProjects(Pageable pageable);

    @Operation(summary = "Archive project")
    void archiveProject(@PathVariable Long projectId);
}
