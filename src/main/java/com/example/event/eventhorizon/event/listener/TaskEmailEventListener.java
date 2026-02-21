package com.example.event.eventhorizon.event.listener;

import com.example.event.eventhorizon.event.TaskChangedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class TaskEmailEventListener {

    private final JavaMailSender mailSender;

    @Async
    @EventListener
    public void onTaskChanged(TaskChangedEvent event) {
        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setTo("noreply@example.local");
            msg.setSubject("Task event: " + event.taskId());
            msg.setText("Task " + event.taskId() + " action=" + event.action() + " " + event.oldStatus() + " -> " + event.newStatus());
            mailSender.send(msg);
        } catch (Exception ex) {
            log.warn("Mail listener failed for task {}", event.taskId(), ex);
        }
    }
}
