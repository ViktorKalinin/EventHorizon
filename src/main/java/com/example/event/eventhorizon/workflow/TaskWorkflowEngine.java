package com.example.event.eventhorizon.workflow;

import com.example.event.eventhorizon.model.enums.TaskStatus;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

@Component
public class TaskWorkflowEngine {

    private final Map<TaskStatus, Set<TaskStatus>> transitions = new EnumMap<>(TaskStatus.class);

    public TaskWorkflowEngine() {
        transitions.put(TaskStatus.BACKLOG, EnumSet.of(TaskStatus.OPEN));
        transitions.put(TaskStatus.OPEN, EnumSet.of(TaskStatus.IN_PROGRESS));
        transitions.put(TaskStatus.IN_PROGRESS, EnumSet.of(TaskStatus.REVIEW, TaskStatus.OPEN));
        transitions.put(TaskStatus.REVIEW, EnumSet.of(TaskStatus.DONE, TaskStatus.IN_PROGRESS));
        transitions.put(TaskStatus.DONE, EnumSet.of(TaskStatus.CLOSED, TaskStatus.REOPENED));
        transitions.put(TaskStatus.REOPENED, EnumSet.of(TaskStatus.IN_PROGRESS));
        transitions.put(TaskStatus.CLOSED, EnumSet.noneOf(TaskStatus.class));
    }

    public boolean canTransition(TaskStatus from, TaskStatus to) {
        if (from == to) {
            return true;
        }
        return transitions.getOrDefault(from, EnumSet.noneOf(TaskStatus.class)).contains(to);
    }
}
