package com.example.event.eventhorizon.event.listener;

import com.example.event.eventhorizon.event.TaskChangedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class TaskCacheEventListener {

    private final CacheManager cacheManager;

    @Async
    @EventListener
    public void onTaskChanged(TaskChangedEvent event) {
        Cache tasksCache = cacheManager.getCache("tasks");
        if (tasksCache != null) {
            tasksCache.evict(event.taskId());
            log.debug("Task cache evicted for taskId={}", event.taskId());
        }
    }
}
