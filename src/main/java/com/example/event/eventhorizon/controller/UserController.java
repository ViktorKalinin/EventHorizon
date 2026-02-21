package com.example.event.eventhorizon.controller;

import com.example.event.eventhorizon.model.dto.UserDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@Tag(name = "Users")
public interface UserController {
    @Operation(summary = "Create user")
    UserDto createUser(@Valid @RequestBody UserDto userDto);

    @Operation(summary = "Update user")
    UserDto updateUser(@PathVariable Long userId, @Valid @RequestBody UserDto userDto);

    @Operation(summary = "Get user by id")
    UserDto getUser(@PathVariable Long userId);

    @Operation(summary = "Get users page")
    Page<UserDto> getAllUsers(Pageable pageable);

    @Operation(summary = "Deactivate user")
    void deactivate(@PathVariable Long userId);
}
