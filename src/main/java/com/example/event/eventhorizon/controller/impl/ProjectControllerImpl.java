package com.example.event.eventhorizon.controller.impl;

import com.example.event.eventhorizon.controller.ProjectController;
import com.example.event.eventhorizon.model.dto.ProjectDto;
import com.example.event.eventhorizon.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/projects")
public class ProjectControllerImpl implements ProjectController {

    private final ProjectService projectService;

    @Override
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProjectDto createProject(@Valid @RequestBody ProjectDto projectDto) {
        return projectService.createProject(projectDto);
    }

    @Override
    @PutMapping("/{projectId}")
    public ProjectDto updateProject(@PathVariable Long projectId, @Valid @RequestBody ProjectDto projectDto) {
        return projectService.updateProject(projectId, projectDto);
    }

    @Override
    @GetMapping("/{projectId}")
    public ProjectDto getProject(@PathVariable Long projectId) {
        return projectService.getProjectById(projectId);
    }

    @Override
    @GetMapping
    public Page<ProjectDto> getAllProjects(Pageable pageable) {
        return projectService.getAllProjects(pageable);
    }

    @Override
    @PatchMapping("/{projectId}/archive")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void archiveProject(@PathVariable Long projectId) {
        projectService.archiveProject(projectId);
    }
}
