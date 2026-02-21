package com.example.event.eventhorizon.service.reporting;

import com.example.event.eventhorizon.exception.EntityNotFoundException;
import com.example.event.eventhorizon.mapper.TaskMapper;
import com.example.event.eventhorizon.model.dto.BurndownPointDto;
import com.example.event.eventhorizon.model.dto.ProjectProgressDto;
import com.example.event.eventhorizon.model.dto.TaskDto;
import com.example.event.eventhorizon.model.entity.SprintEntity;
import com.example.event.eventhorizon.model.entity.TaskEntity;
import com.example.event.eventhorizon.model.enums.TaskStatus;
import com.example.event.eventhorizon.repository.ProjectRepository;
import com.example.event.eventhorizon.repository.SprintRepository;
import com.example.event.eventhorizon.repository.TaskRepository;
import com.example.event.eventhorizon.service.ReportingService;
import com.example.event.eventhorizon.service.progress.TaskProgressCalculator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportingServiceImpl implements ReportingService {

    private final TaskRepository taskRepository;
    private final SprintRepository sprintRepository;
    private final ProjectRepository projectRepository;
    private final TaskMapper taskMapper;
    private final TaskProgressCalculator taskProgressCalculator;

    @Override
    @Transactional(readOnly = true)
    public List<TaskDto> findUserTasksDueInHours(Long userId, int hours) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime to = now.plusHours(hours);
        return taskRepository.findByAssignedToUserIdAndDeadlineBetweenAndStatusNot(userId, now, to, TaskStatus.DONE)
                .stream().map(taskMapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BurndownPointDto> buildSprintBurndown(Long sprintId) {
        SprintEntity sprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new EntityNotFoundException("Sprint not found by id: " + sprintId));

        List<TaskEntity> allSprintTasks = taskRepository.findBySprintSprintId(sprintId);
        int totalPoints = allSprintTasks.stream().map(task -> task.getStoryPoints() == null ? 0 : task.getStoryPoints())
                .reduce(0, Integer::sum);

        LocalDate start = sprint.getStartDate();
        LocalDate end = sprint.getEndDate();
        List<BurndownPointDto> points = new ArrayList<>();

        for (LocalDate d = start; !d.isAfter(end); d = d.plusDays(1)) {
            LocalDateTime endOfDay = d.atTime(23, 59, 59);
            int completedByDay = allSprintTasks.stream()
                    .filter(t -> t.getCompletedAt() != null)
                    .filter(t -> !t.getCompletedAt().isAfter(endOfDay))
                    .map(t -> t.getStoryPoints() == null ? 0 : t.getStoryPoints())
                    .reduce(0, Integer::sum);

            points.add(BurndownPointDto.builder()
                    .date(d)
                    .remainingStoryPoints(Math.max(totalPoints - completedByDay, 0))
                    .build());
        }

        points.sort(Comparator.comparing(BurndownPointDto::getDate));
        return points;
    }

    @Override
    @Transactional(readOnly = true)
    public ProjectProgressDto calculateProjectProgress(Long projectId) {
        projectRepository.findById(projectId)
                .orElseThrow(() -> new EntityNotFoundException("Project not found by id: " + projectId));

        List<TaskEntity> projectTasks = taskRepository.findByProjectProjectId(projectId);
        int progress = taskProgressCalculator.calculateProjectProgress(projectTasks);
        return ProjectProgressDto.builder().projectId(projectId).progressPercent(progress).build();
    }
}
