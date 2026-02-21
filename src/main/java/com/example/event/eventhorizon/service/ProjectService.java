package com.example.event.eventhorizon.service;

import com.example.event.eventhorizon.model.dto.ProjectDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProjectService {
    ProjectDto createProject(ProjectDto projectDto);

    ProjectDto updateProject(Long projectId, ProjectDto projectDto);

    ProjectDto getProjectById(Long projectId);

    Page<ProjectDto> getAllProjects(Pageable pageable);

    void archiveProject(Long projectId);
}
