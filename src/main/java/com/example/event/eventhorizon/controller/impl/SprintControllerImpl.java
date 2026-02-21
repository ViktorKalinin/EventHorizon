package com.example.event.eventhorizon.controller.impl;

import com.example.event.eventhorizon.controller.SprintController;
import com.example.event.eventhorizon.model.dto.SprintDto;
import com.example.event.eventhorizon.service.SprintService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/sprints")
public class SprintControllerImpl implements SprintController {

    private final SprintService sprintService;

    @Override
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SprintDto createSprint(@Valid @RequestBody SprintDto sprintDto) {
        return sprintService.createSprint(sprintDto);
    }

    @Override
    @PutMapping("/{sprintId}")
    public SprintDto updateSprint(@PathVariable Long sprintId, @Valid @RequestBody SprintDto sprintDto) {
        return sprintService.updateSprint(sprintId, sprintDto);
    }

    @Override
    @GetMapping("/{sprintId}")
    public SprintDto getSprint(@PathVariable Long sprintId) {
        return sprintService.getSprintById(sprintId);
    }

    @Override
    @GetMapping("/project/{projectId}")
    public Page<SprintDto> getByProject(@PathVariable Long projectId, Pageable pageable) {
        return sprintService.getSprintsByProjectId(projectId, pageable);
    }

    @Override
    @DeleteMapping("/{sprintId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSprint(@PathVariable Long sprintId) {
        sprintService.deleteSprint(sprintId);
    }
}
