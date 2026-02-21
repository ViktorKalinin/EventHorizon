package com.example.event.eventhorizon.mapper;

import com.example.event.eventhorizon.model.dto.ProjectDto;
import com.example.event.eventhorizon.model.entity.ProjectEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProjectMapper {

    @Mapping(target = "tasks", ignore = true)
    @Mapping(target = "createData", ignore = true)
    @Mapping(target = "updateData", ignore = true)
    ProjectEntity mapProjectDtoToEntity(ProjectDto projectDto);

    @Mapping(target = "tasks", ignore = true)
    ProjectDto mapProjectEntityToDto(ProjectEntity projectEntity);
}
