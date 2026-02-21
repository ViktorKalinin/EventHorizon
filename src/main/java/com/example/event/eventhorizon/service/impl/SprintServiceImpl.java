package com.example.event.eventhorizon.service.impl;

import com.example.event.eventhorizon.exception.EntityNotFoundException;
import com.example.event.eventhorizon.mapper.SprintMapper;
import com.example.event.eventhorizon.model.dto.SprintDto;
import com.example.event.eventhorizon.model.entity.ProjectEntity;
import com.example.event.eventhorizon.model.entity.SprintEntity;
import com.example.event.eventhorizon.model.valueobject.CreateData;
import com.example.event.eventhorizon.model.valueobject.UpdateData;
import com.example.event.eventhorizon.repository.ProjectRepository;
import com.example.event.eventhorizon.repository.SprintRepository;
import com.example.event.eventhorizon.service.SprintService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZonedDateTime;

@Service
@RequiredArgsConstructor
public class SprintServiceImpl implements SprintService {

    private final SprintRepository sprintRepository;
    private final ProjectRepository projectRepository;
    private final SprintMapper sprintMapper;

    @Override
    @Transactional
    public SprintDto createSprint(SprintDto sprintDto) {
        ProjectEntity project = projectRepository.findById(sprintDto.getProjectId())
                .orElseThrow(() -> new EntityNotFoundException("Project not found by id: " + sprintDto.getProjectId()));

        SprintEntity entity = sprintMapper.toEntity(sprintDto);
        entity.setProject(project);
        entity.setCreateData(new CreateData(0L, ZonedDateTime.now()));
        entity.setUpdateData(new UpdateData(0L, ZonedDateTime.now()));

        return sprintMapper.toDto(sprintRepository.save(entity));
    }

    @Override
    @Transactional
    public SprintDto updateSprint(Long sprintId, SprintDto sprintDto) {
        SprintEntity entity = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new EntityNotFoundException("Sprint not found by id: " + sprintId));

        entity.setSprintName(sprintDto.getSprintName());
        entity.setGoal(sprintDto.getGoal());
        entity.setStartDate(sprintDto.getStartDate());
        entity.setEndDate(sprintDto.getEndDate());
        entity.setStatus(sprintDto.getStatus());
        entity.setUpdateData(new UpdateData(0L, ZonedDateTime.now()));

        return sprintMapper.toDto(sprintRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public SprintDto getSprintById(Long sprintId) {
        SprintEntity entity = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new EntityNotFoundException("Sprint not found by id: " + sprintId));
        return sprintMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SprintDto> getSprintsByProjectId(Long projectId, Pageable pageable) {
        return sprintRepository.findByProjectProjectId(projectId, pageable).map(sprintMapper::toDto);
    }

    @Override
    @Transactional
    public void deleteSprint(Long sprintId) {
        SprintEntity entity = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new EntityNotFoundException("Sprint not found by id: " + sprintId));
        sprintRepository.delete(entity);
    }
}
