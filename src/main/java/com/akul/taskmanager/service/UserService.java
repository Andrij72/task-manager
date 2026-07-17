package com.akul.taskmanager.service;

import com.akul.taskmanager.domain.entity.UserEntity;
import com.akul.taskmanager.dto.response.TaskShortResponse;
import com.akul.taskmanager.dto.response.UserDetailResponse;
import com.akul.taskmanager.dto.request.UserRequest;
import com.akul.taskmanager.dto.response.UserResponse;
import com.akul.taskmanager.exception.EmailAlreadyExistsException;
import com.akul.taskmanager.exception.UserNotFoundException;
import com.akul.taskmanager.mapper.TaskMapper;
import com.akul.taskmanager.mapper.UserMapper;
import com.akul.taskmanager.repository.TaskRepository;
import com.akul.taskmanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * UserService.java.
 *
 * @author Andrii Kulynych
 * @since 5/15/2026
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final TaskMapper taskMapper;
    private final TaskRepository taskRepository;

    @Transactional
    public UserResponse createUser(UserRequest userRequest) {
        if (userRepository.existsByEmail(userRequest.email())) {
            throw new EmailAlreadyExistsException(userRequest.email());
        }
        UserEntity newUser = userMapper.toEntity(userRequest);
        UserEntity savedUser = userRepository.save(newUser);

        return userMapper.toDto(savedUser);
    }

    public UserResponse getById(Long id) {
        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        return userMapper.toDto(userEntity);
    }

    public UserResponse getByEmail(String email) {
        UserEntity user = userRepository.findByEmail(email).orElseThrow(() -> new UserNotFoundException(email));
        return userMapper.toDto(user);
    }


    public Page<UserResponse> getAll(Pageable pageable) {
        return userRepository.findAll(pageable)
                .map(userMapper::toDto);


    }

    public UserDetailResponse getUserWithTasks(Long id) {
        UserEntity userEntity = userRepository.findById(id).
                orElseThrow(() -> new UserNotFoundException(id));
        List<TaskShortResponse> tasks = taskRepository.findByUserId(id)
                .stream()
                .map(taskMapper::toShortDto)
                .toList();
        return userMapper.toUserDetailResponse(userEntity, tasks);
    }

    @Transactional
    public UserResponse updateUser(Long id, UserRequest userRequest) {
        UserEntity userUpd = getUserOrThrow(id);
        checkEmailExists(userRequest.email(), id);
        userUpd.setName(userRequest.name());
        userUpd.setEmail(userRequest.email());

        return userMapper.toDto(userUpd);
    }

    private void checkEmailExists(String email, Long currentUserId) {

        userRepository.findByEmail(email)
                .filter(user -> !user.getId().equals(currentUserId))
                .ifPresent(user -> {
                    throw new EmailAlreadyExistsException(email);
                });
    }

    @Transactional
    public void deleteUser(Long id) {
        UserEntity userDlt = getUserOrThrow(id);
        userRepository.delete(userDlt);
    }

    private UserEntity getUserOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }
}
