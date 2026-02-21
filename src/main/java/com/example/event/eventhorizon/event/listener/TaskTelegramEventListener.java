package com.example.event.eventhorizon.event.listener;

import com.example.event.eventhorizon.event.TaskChangedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class TaskTelegramEventListener {

    @Async
    @EventListener
    public void onTaskChanged(TaskChangedEvent event) {
        log.info("[TelegramStubEvent] taskId={}, actorId={}, action={}, from={}, to={}",
                event.taskId(), event.actorId(), event.action(), event.oldStatus(), event.newStatus());
    }
}
