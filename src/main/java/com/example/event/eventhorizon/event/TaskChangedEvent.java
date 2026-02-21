package com.example.event.eventhorizon.event;

import com.example.event.eventhorizon.model.enums.TaskStatus;

import java.time.ZonedDateTime;

public record TaskChangedEvent(
        Long taskId,
        Long actorId,
        TaskStatus oldStatus,
        TaskStatus newStatus,
        String action,
        ZonedDateTime happenedAt) {
}
