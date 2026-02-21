package com.example.event.eventhorizon.mapper;

import com.example.event.eventhorizon.model.dto.TaskCommentDto;
import com.example.event.eventhorizon.model.entity.TaskCommentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TaskCommentMapper {

    @Mapping(target = "taskId", source = "task.taskId")
    @Mapping(target = "authorId", source = "author.userId")
    TaskCommentDto toDto(TaskCommentEntity entity);

    @Mapping(target = "task", ignore = true)
    @Mapping(target = "author", ignore = true)
    TaskCommentEntity toEntity(TaskCommentDto dto);
}
