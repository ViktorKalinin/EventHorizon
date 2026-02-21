package com.example.event.eventhorizon.service.validation;

import com.example.event.eventhorizon.exception.ValidationException;
import com.example.event.eventhorizon.model.dto.TaskDto;
import org.springframework.stereotype.Component;

@Component
public class TaskValidate {

    public void validate(TaskDto taskDto) {
        if (taskDto == null) {
            throw new ValidationException("Task payload is null");
        }
        if (taskDto.getTitle() == null || taskDto.getTitle().isBlank()) {
            throw new ValidationException("Task title is required");
        }
        if (taskDto.getPriority() == null) {
            throw new ValidationException("Task priority is required");
        }
        if (taskDto.getStatus() == null) {
            throw new ValidationException("Task status is required");
        }
        if (taskDto.getProjectId() == null) {
            throw new ValidationException("Project id is required");
        }
        if (taskDto.getAssignedBy() == null) {
            throw new ValidationException("Reporter id is required");
        }
    }
}
