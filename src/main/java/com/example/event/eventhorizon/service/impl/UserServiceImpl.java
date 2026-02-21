package com.example.event.eventhorizon.service.impl;

import com.example.event.eventhorizon.exception.ConflictException;
import com.example.event.eventhorizon.exception.EntityNotFoundException;
import com.example.event.eventhorizon.mapper.UserMapper;
import com.example.event.eventhorizon.model.dto.UserDto;
import com.example.event.eventhorizon.model.entity.UserEntity;
import com.example.event.eventhorizon.model.valueobject.CreateData;
import com.example.event.eventhorizon.model.valueobject.UpdateData;
import com.example.event.eventhorizon.repository.UserRepository;
import com.example.event.eventhorizon.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZonedDateTime;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    @Transactional
    @CachePut(cacheNames = "users", key = "#result.userId")
    public UserDto createUser(UserDto userDto) {
        userRepository.findByUsername(userDto.getUsername()).ifPresent(user -> {
            throw new ConflictException("User with username '" + userDto.getUsername() + "' already exists");
        });
        userRepository.findByEmail(userDto.getEmail()).ifPresent(user -> {
            throw new ConflictException("User with email '" + userDto.getEmail() + "' already exists");
        });

        UserEntity entity = userMapper.toEntity(userDto);
        entity.setCreateData(new CreateData(0L, ZonedDateTime.now()));
        entity.setUpdateData(new UpdateData(0L, ZonedDateTime.now()));
        entity.setIsActive(Boolean.TRUE);

        return userMapper.toDto(userRepository.save(entity));
    }

    @Override
    @Transactional
    @CachePut(cacheNames = "users", key = "#userId")
    public UserDto updateUser(Long userId, UserDto userDto) {
        UserEntity entity = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found by id: " + userId));

        entity.setDisplayName(userDto.getDisplayName());
        entity.setEmail(userDto.getEmail());
        entity.setUpdateData(new UpdateData(0L, ZonedDateTime.now()));
        entity.setIsActive(userDto.getIsActive() == null ? entity.getIsActive() : userDto.getIsActive());

        return userMapper.toDto(userRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable(cacheNames = "users", key = "#userId")
    public UserDto getUserById(Long userId) {
        UserEntity entity = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found by id: " + userId));
        return userMapper.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserDto> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable).map(userMapper::toDto);
    }

    @Override
    @Transactional
    @CacheEvict(cacheNames = "users", key = "#userId")
    public void deactivateUser(Long userId) {
        UserEntity entity = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found by id: " + userId));
        entity.setIsActive(Boolean.FALSE);
        entity.setUpdateData(new UpdateData(0L, ZonedDateTime.now()));
        userRepository.save(entity);
    }
}
