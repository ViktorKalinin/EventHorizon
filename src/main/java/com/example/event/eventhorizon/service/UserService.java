package com.example.event.eventhorizon.service;

import com.example.event.eventhorizon.model.dto.UserDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    UserDto createUser(UserDto userDto);

    UserDto updateUser(Long userId, UserDto userDto);

    UserDto getUserById(Long userId);

    Page<UserDto> getAllUsers(Pageable pageable);

    void deactivateUser(Long userId);
}
