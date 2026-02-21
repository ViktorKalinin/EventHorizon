package com.example.event.eventhorizon.service.progress;

import com.example.event.eventhorizon.model.entity.TaskEntity;
import com.example.event.eventhorizon.model.enums.TaskStatus;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class TaskProgressCalculator {

    public int calculateTaskProgress(Long taskId, List<TaskEntity> projectTasks) {
        Map<Long, TaskEntity> byId = new HashMap<>();
        Map<Long, List<TaskEntity>> children = new HashMap<>();

        for (TaskEntity task : projectTasks) {
            byId.put(task.getTaskId(), task);
            Long parentId = task.getParentTask() == null ? null : task.getParentTask().getTaskId();
            children.computeIfAbsent(parentId, k -> new ArrayList<>()).add(task);
        }

        TaskEntity root = byId.get(taskId);
        if (root == null) {
            return 0;
        }
        return recursiveProgress(root, children);
    }

    public int calculateProjectProgress(List<TaskEntity> projectTasks) {
        if (projectTasks.isEmpty()) {
            return 0;
        }

        Map<Long, List<TaskEntity>> children = new HashMap<>();
        for (TaskEntity task : projectTasks) {
            Long parentId = task.getParentTask() == null ? null : task.getParentTask().getTaskId();
            children.computeIfAbsent(parentId, k -> new ArrayList<>()).add(task);
        }

        List<TaskEntity> roots = children.getOrDefault(null, List.of());
        if (roots.isEmpty()) {
            return 0;
        }

        int total = 0;
        for (TaskEntity root : roots) {
            total += recursiveProgress(root, children);
        }
        return Math.round((float) total / roots.size());
    }

    private int recursiveProgress(TaskEntity task, Map<Long, List<TaskEntity>> children) {
        List<TaskEntity> subTasks = children.getOrDefault(task.getTaskId(), List.of());
        if (subTasks.isEmpty()) {
            return isClosed(task) ? 100 : 0;
        }

        int sum = 0;
        for (TaskEntity child : subTasks) {
            sum += recursiveProgress(child, children);
        }
        return Math.round((float) sum / subTasks.size());
    }

    private boolean isClosed(TaskEntity task) {
        return task.getStatus() == TaskStatus.DONE || task.getStatus() == TaskStatus.CLOSED;
    }
}
