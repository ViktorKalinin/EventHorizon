package com.example.event.eventhorizon.mapper;

import com.example.event.eventhorizon.model.dto.TaskDto;
import com.example.event.eventhorizon.model.entity.TaskEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TaskMapper {

    @Mapping(target = "projectId", ignore = true)
    TaskEntity mapTaskDtoToEntity(TaskDto taskDto);

    @Mapping(target = "createData", ignore = true)
    @Mapping(target = "updateData", ignore = true)
    TaskDto mapTaskEntityToDto(TaskEntity taskEntity);
}
