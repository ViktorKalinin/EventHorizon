package com.example.event.eventhorizon.controller;

import com.example.event.eventhorizon.model.dto.SprintDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@Tag(name = "Sprints")
public interface SprintController {
    @Operation(summary = "Create sprint")
    SprintDto createSprint(@Valid @RequestBody SprintDto sprintDto);

    @Operation(summary = "Update sprint")
    SprintDto updateSprint(@PathVariable Long sprintId, @Valid @RequestBody SprintDto sprintDto);

    @Operation(summary = "Get sprint by id")
    SprintDto getSprint(@PathVariable Long sprintId);

    @Operation(summary = "Get sprints by project page")
    Page<SprintDto> getByProject(@PathVariable Long projectId, Pageable pageable);

    @Operation(summary = "Delete sprint")
    void deleteSprint(@PathVariable Long sprintId);
}
