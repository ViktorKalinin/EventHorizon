package com.example.event.eventhorizon.controller;

import com.example.event.eventhorizon.model.dto.BurndownPointDto;
import com.example.event.eventhorizon.model.dto.ProjectProgressDto;
import com.example.event.eventhorizon.model.dto.TaskDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Tag(name = "Reporting")
public interface ReportingController {
    @Operation(summary = "Tasks due in hours for user")
    List<TaskDto> tasksDueInHours(@PathVariable Long userId, @RequestParam(defaultValue = "48") int hours);

    @Operation(summary = "Sprint burn-down chart")
    List<BurndownPointDto> sprintBurndown(@PathVariable Long sprintId);

    @Operation(summary = "Project progress based on hierarchical subtasks")
    ProjectProgressDto projectProgress(@PathVariable Long projectId);
}
