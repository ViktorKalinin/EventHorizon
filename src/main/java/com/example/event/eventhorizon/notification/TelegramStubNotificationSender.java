package com.example.event.eventhorizon.notification;

import com.example.event.eventhorizon.model.entity.TaskEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class TelegramStubNotificationSender implements NotificationSender {

    @Override
    public void notifyTaskAssigned(TaskEntity taskEntity) {
        log.info("[TelegramStub] Task {} assigned to user {}", taskEntity.getTaskId(),
                taskEntity.getAssignedTo() != null ? taskEntity.getAssignedTo().getUserId() : null);
    }

    @Override
    public void notifyTaskUpdated(TaskEntity taskEntity, String oldStatus, String newStatus) {
        log.info("[TelegramStub] Task {} status changed: {} -> {}", taskEntity.getTaskId(), oldStatus, newStatus);
    }
}
