package com.example.event.eventhorizon.mapper;

import com.example.event.eventhorizon.model.dto.TaskAttachmentDto;
import com.example.event.eventhorizon.model.entity.TaskAttachmentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TaskAttachmentMapper {

    @Mapping(target = "taskId", source = "task.taskId")
    @Mapping(target = "uploadedBy", source = "uploadedBy.userId")
    TaskAttachmentDto toDto(TaskAttachmentEntity entity);

    @Mapping(target = "task", ignore = true)
    @Mapping(target = "uploadedBy", ignore = true)
    TaskAttachmentEntity toEntity(TaskAttachmentDto dto);
}
