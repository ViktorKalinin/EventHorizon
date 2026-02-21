package com.example.event.eventhorizon.mapper;

import com.example.event.eventhorizon.model.dto.UserDto;
import com.example.event.eventhorizon.model.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {

    UserDto toDto(UserEntity userEntity);

    @Mapping(target = "createData", ignore = true)
    @Mapping(target = "updateData", ignore = true)
    UserEntity toEntity(UserDto userDto);
}
