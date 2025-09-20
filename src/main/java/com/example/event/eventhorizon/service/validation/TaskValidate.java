package com.example.event.eventhorizon.service.validation;

import com.example.event.eventhorizon.model.dto.TaskDto;
import org.apache.kafka.common.security.oauthbearer.internals.secured.ValidateException;
import org.springframework.stereotype.Service;

@Service
public class TaskValidate {
    //TODO: Будет реализовано позже
    public void validate(TaskDto taskDto) {
        if (taskDto == null) {
            throw new ValidateException("TaskDto is null");
        }
    }
}
