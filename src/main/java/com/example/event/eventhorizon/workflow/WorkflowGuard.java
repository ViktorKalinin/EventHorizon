package com.example.event.eventhorizon.workflow;

import com.example.event.eventhorizon.exception.ValidationException;
import com.example.event.eventhorizon.model.enums.TaskStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class WorkflowGuard {

    private final TaskWorkflowEngine workflowEngine;

    public void validateTransition(TaskStatus from, TaskStatus to) {
        if (!workflowEngine.canTransition(from, to)) {
            throw new ValidationException("Invalid workflow transition: " + from + " -> " + to);
        }
    }
}
