package com.example.event.eventhorizon.notification;

import com.example.event.eventhorizon.model.entity.TaskEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final List<NotificationSender> senders;

    public void notifyTaskAssigned(TaskEntity taskEntity) {
        senders.forEach(sender -> sender.notifyTaskAssigned(taskEntity));
    }

    public void notifyTaskUpdated(TaskEntity taskEntity, String oldStatus, String newStatus) {
        senders.forEach(sender -> sender.notifyTaskUpdated(taskEntity, oldStatus, newStatus));
    }
}
