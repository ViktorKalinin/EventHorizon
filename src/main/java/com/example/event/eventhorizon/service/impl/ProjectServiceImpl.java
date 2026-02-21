package com.example.event.eventhorizon.service.impl;

import com.example.event.eventhorizon.exception.ConflictException;
import com.example.event.eventhorizon.exception.EntityNotFoundException;
import com.example.event.eventhorizon.mapper.ProjectMapper;
import com.example.event.eventhorizon.model.dto.ProjectDto;
import com.example.event.eventhorizon.model.entity.ProjectEntity;
import com.example.event.eventhorizon.model.valueobject.CreateData;
import com.example.event.eventhorizon.model.valueobject.UpdateData;
import com.example.event.eventhorizon.repository.ProjectRepository;
import com.example.event.eventhorizon.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZonedDateTime;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectMapper projectMapper;

    @Override
    @Transactional
    @CachePut(cacheNames = "projects", key = "#result.projectId")
    public ProjectDto createProject(ProjectDto projectDto) {
        projectRepository.findByProjectName(projectDto.getProjectName()).ifPresent(existing -> {
            throw new ConflictException("Project with name '" + projectDto.getProjectName() + "' already exists");
        });

        ProjectEntity entity = projectMapper.mapProjectDtoToEntity(projectDto);
        entity.setCreateData(new CreateData(0L, ZonedDateTime.now()));
        entity.setUpdateData(new UpdateData(0L, ZonedDateTime.now()));
        entity.setIsArchived(Boolean.FALSE);

        return projectMapper.mapProjectEntityToDto(projectRepository.save(entity));
    }

    @Override
    @Transactional
    @CachePut(cacheNames = "projects", key = "#projectId")
    public ProjectDto updateProject(Long projectId, ProjectDto projectDto) {
        ProjectEntity entity = projectRepository.findById(projectId)
                .orElseThrow(() -> new EntityNotFoundException("Project not found by id: " + projectId));

        entity.setProjectName(projectDto.getProjectName());
        entity.setDescription(projectDto.getDescription());
        entity.setIsArchived(projectDto.getIsArchived() != null ? projectDto.getIsArchived() : entity.getIsArchived());
        entity.setUpdateData(new UpdateData(0L, ZonedDateTime.now()));

        return projectMapper.mapProjectEntityToDto(projectRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable(cacheNames = "projects", key = "#projectId")
    public ProjectDto getProjectById(Long projectId) {
        ProjectEntity entity = projectRepository.findById(projectId)
                .orElseThrow(() -> new EntityNotFoundException("Project not found by id: " + projectId));
        return projectMapper.mapProjectEntityToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProjectDto> getAllProjects(Pageable pageable) {
        return projectRepository.findAll(pageable).map(projectMapper::mapProjectEntityToDto);
    }

    @Override
    @Transactional
    @CacheEvict(cacheNames = "projects", key = "#projectId")
    public void archiveProject(Long projectId) {
        ProjectEntity entity = projectRepository.findById(projectId)
                .orElseThrow(() -> new EntityNotFoundException("Project not found by id: " + projectId));
        entity.setIsArchived(Boolean.TRUE);
        entity.setUpdateData(new UpdateData(0L, ZonedDateTime.now()));
        projectRepository.save(entity);
    }
}
