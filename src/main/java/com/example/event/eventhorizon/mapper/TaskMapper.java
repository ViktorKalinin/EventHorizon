package com.example.event.eventhorizon.mapper;

import com.example.event.eventhorizon.model.dto.TaskDto;
import com.example.event.eventhorizon.model.entity.TaskEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TaskMapper {

    @Mapping(target = "assignedBy", source = "assignedBy.userId")
    @Mapping(target = "assignedTo", source = "assignedTo.userId")
    @Mapping(target = "projectId", source = "project.projectId")
    @Mapping(target = "sprintId", source = "sprint.sprintId")
    @Mapping(target = "parentTaskId", source = "parentTask.taskId")
    @Mapping(target = "progressPercent", ignore = true)
    TaskDto toDto(TaskEntity taskEntity);

    @Mapping(target = "assignedBy", ignore = true)
    @Mapping(target = "assignedTo", ignore = true)
    @Mapping(target = "project", ignore = true)
    @Mapping(target = "sprint", ignore = true)
    @Mapping(target = "parentTask", ignore = true)
    @Mapping(target = "subTasks", ignore = true)
    @Mapping(target = "createData", ignore = true)
    @Mapping(target = "updateData", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "version", ignore = true)
    TaskEntity toEntity(TaskDto taskDto);
}
