package com.example.event.eventhorizon.service;

import com.example.event.eventhorizon.model.dto.TaskDto;

public interface TaskService {

    TaskDto createTask(TaskDto taskDto);

    TaskDto updateTask(TaskDto taskDto);

    TaskDto getTaskById(long id);
}