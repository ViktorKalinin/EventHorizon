package com.example.event.eventhorizon.service;

import com.example.event.eventhorizon.model.dto.SprintDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SprintService {
    SprintDto createSprint(SprintDto sprintDto);

    SprintDto updateSprint(Long sprintId, SprintDto sprintDto);

    SprintDto getSprintById(Long sprintId);

    Page<SprintDto> getSprintsByProjectId(Long projectId, Pageable pageable);

    void deleteSprint(Long sprintId);
}
