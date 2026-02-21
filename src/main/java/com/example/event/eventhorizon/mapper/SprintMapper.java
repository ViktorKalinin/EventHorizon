package com.example.event.eventhorizon.mapper;

import com.example.event.eventhorizon.model.dto.SprintDto;
import com.example.event.eventhorizon.model.entity.SprintEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface SprintMapper {

    @Mapping(target = "projectId", source = "project.projectId")
    SprintDto toDto(SprintEntity sprintEntity);

    @Mapping(target = "project", ignore = true)
    @Mapping(target = "createData", ignore = true)
    @Mapping(target = "updateData", ignore = true)
    SprintEntity toEntity(SprintDto sprintDto);
}
