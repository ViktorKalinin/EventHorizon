package com.example.event.eventhorizon.notification;

import com.example.event.eventhorizon.model.entity.TaskEntity;

public interface NotificationSender {
    void notifyTaskAssigned(TaskEntity taskEntity);

    void notifyTaskUpdated(TaskEntity taskEntity, String oldStatus, String newStatus);
}
