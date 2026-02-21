package com.example.event.eventhorizon.service;

import com.example.event.eventhorizon.model.dto.BurndownPointDto;
import com.example.event.eventhorizon.model.dto.ProjectProgressDto;
import com.example.event.eventhorizon.model.dto.TaskDto;

import java.util.List;

public interface ReportingService {
    List<TaskDto> findUserTasksDueInHours(Long userId, int hours);

    List<BurndownPointDto> buildSprintBurndown(Long sprintId);

    ProjectProgressDto calculateProjectProgress(Long projectId);
}
