package com.example.event.eventhorizon.mapper;

import com.example.event.eventhorizon.model.dto.TaskAuditLogDto;
import com.example.event.eventhorizon.model.entity.TaskAuditLogEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TaskAuditLogMapper {

    @Mapping(target = "taskId", source = "task.taskId")
    @Mapping(target = "authorId", source = "author.userId")
    TaskAuditLogDto toDto(TaskAuditLogEntity entity);
}
