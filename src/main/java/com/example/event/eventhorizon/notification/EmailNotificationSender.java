package com.example.event.eventhorizon.notification;

import com.example.event.eventhorizon.model.entity.TaskEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(prefix = "notifications.email", name = "enabled", havingValue = "true")
public class EmailNotificationSender implements NotificationSender {

    private final JavaMailSender mailSender;

    @Override
    public void notifyTaskAssigned(TaskEntity taskEntity) {
        if (taskEntity.getAssignedTo() == null || taskEntity.getAssignedTo().getEmail() == null) {
            return;
        }

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(taskEntity.getAssignedTo().getEmail());
        message.setSubject("Task assigned: " + taskEntity.getTitle());
        message.setText("Task #" + taskEntity.getTaskId() + " has been assigned to you.");

        try {
            mailSender.send(message);
        } catch (Exception ex) {
            log.warn("Cannot send assignment email for task {}", taskEntity.getTaskId(), ex);
        }
    }

    @Override
    public void notifyTaskUpdated(TaskEntity taskEntity, String oldStatus, String newStatus) {
        if (taskEntity.getAssignedTo() == null || taskEntity.getAssignedTo().getEmail() == null) {
            return;
        }

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(taskEntity.getAssignedTo().getEmail());
        message.setSubject("Task updated: " + taskEntity.getTitle());
        message.setText("Task #" + taskEntity.getTaskId() + " status changed: " + oldStatus + " -> " + newStatus);

        try {
            mailSender.send(message);
        } catch (Exception ex) {
            log.warn("Cannot send update email for task {}", taskEntity.getTaskId(), ex);
        }
    }
}
