package com.example.event.eventhorizon.service.impl;

import com.example.event.eventhorizon.exception.EntityNotFoundException;
import com.example.event.eventhorizon.mapper.TaskMapper;
import com.example.event.eventhorizon.model.dto.TaskDto;
import com.example.event.eventhorizon.model.entity.ProjectEntity;
import com.example.event.eventhorizon.model.entity.TaskEntity;
import com.example.event.eventhorizon.repository.ProjectRepository;
import com.example.event.eventhorizon.repository.TaskRepository;
import com.example.event.eventhorizon.service.TaskService;
import com.example.event.eventhorizon.service.validation.TaskValidate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final TaskValidate taskValidate;
    private final TaskMapper taskMapper;

    @Override
    public TaskDto createTask(TaskDto taskDto) {
        taskValidate.validate(taskDto);

        ProjectEntity projectEntity = projectRepository.findById(taskDto.getProjectId())
                .orElseThrow(() -> new EntityNotFoundException("Не удалось найти проект с id: " + taskDto.getProjectId()));

        TaskEntity entity = taskMapper.mapTaskDtoToEntity(taskDto);
        entity.setProject(projectEntity);
        entity = taskRepository.save(entity);

        return taskMapper.mapTaskEntityToDto(entity);
    }

    @Override
    public TaskDto updateTask(TaskDto updatedTaskDto) {
        taskValidate.validate(updatedTaskDto);


        return null;
    }

    @Override
    public TaskDto getTaskById(long id) {
        return null;
    }
}
