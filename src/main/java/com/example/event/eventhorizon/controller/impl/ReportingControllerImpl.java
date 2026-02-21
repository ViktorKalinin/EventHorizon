package com.example.event.eventhorizon.controller.impl;

import com.example.event.eventhorizon.controller.ReportingController;
import com.example.event.eventhorizon.model.dto.BurndownPointDto;
import com.example.event.eventhorizon.model.dto.ProjectProgressDto;
import com.example.event.eventhorizon.model.dto.TaskDto;
import com.example.event.eventhorizon.service.ReportingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/reports")
public class ReportingControllerImpl implements ReportingController {

    private final ReportingService reportingService;

    @Override
    @GetMapping("/users/{userId}/tasks-due")
    public List<TaskDto> tasksDueInHours(@PathVariable Long userId, @RequestParam(defaultValue = "48") int hours) {
        return reportingService.findUserTasksDueInHours(userId, hours);
    }

    @Override
    @GetMapping("/sprints/{sprintId}/burndown")
    public List<BurndownPointDto> sprintBurndown(@PathVariable Long sprintId) {
        return reportingService.buildSprintBurndown(sprintId);
    }

    @Override
    @GetMapping("/projects/{projectId}/progress")
    public ProjectProgressDto projectProgress(@PathVariable Long projectId) {
        return reportingService.calculateProjectProgress(projectId);
    }
}
