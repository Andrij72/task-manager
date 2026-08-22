package com.akul.taskmanager.service;

import com.akul.taskmanager.domain.entity.UserEntity;
import com.akul.taskmanager.domain.enums.Role;
import com.akul.taskmanager.dto.request.RegisterRequest;
import com.akul.taskmanager.dto.response.UserResponse;
import com.akul.taskmanager.exception.EmailAlreadyExistsException;
import com.akul.taskmanager.mapper.TaskMapper;
import com.akul.taskmanager.mapper.UserMapper;
import com.akul.taskmanager.repository.TaskRepository;
import com.akul.taskmanager.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

/**
 * UserServiceTest.java.
 *
 * @author Andrii Kulynych
 * @since 8/15/2026
 */
@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    private static final Long USER_ID = 1L;
    private static final String EMAIL = "anddrii@test.com";


    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper mapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private TaskMapper taskMapper;

    @InjectMocks
    private UserService userService;

    Instant createdAt = Instant.now();

    private static UserEntity newUserEntity() {
        return UserEntity.builder()
                .id(USER_ID)
                .name("Andrii")
                .email(EMAIL)
                .build();
    }

    private UserResponse createUserResponse() {
        return new UserResponse(
                USER_ID,
                "Andrii",
                EMAIL,
                createdAt
        );
    }

    private static RegisterRequest createRegisterRequest() {
        return new RegisterRequest(
                "Andrii",
                EMAIL,
                "12345678");
    }

    @Test
    void createUser_shouldCreateUser() {

        RegisterRequest request = createRegisterRequest();
        UserEntity user = newUserEntity();
        UserResponse expectedResponse = createUserResponse();

        when(userRepository.existsByEmail(request.email()))
                .thenReturn(false);
        when(passwordEncoder.encode(request.password())).thenReturn(("encoded-password"));
        when(userRepository.save(any(UserEntity.class))).thenReturn(user);
        when(mapper.toDto(user)).thenReturn(expectedResponse);

        UserResponse result = userService.createUser(request);

        assertThat(result).isEqualTo(expectedResponse);

        verify(userRepository).existsByEmail(EMAIL);
        verify(passwordEncoder).encode(request.password());
        verify(userRepository).save(argThat(savedUser ->
                savedUser.getEmail().equals(EMAIL) &&
                savedUser.getPassword().equals("encoded-password") &&
                savedUser.getRole() == Role.USER
        ));
        verify(mapper).toDto(user);
    }

    @Test
    void createUser_shouldThrowExceptionWhenEmailAlreadyExists() {

        RegisterRequest request = createRegisterRequest();

        when(userRepository.existsByEmail(EMAIL))
                .thenReturn(true);

        assertThatThrownBy(() -> userService.createUser(request))
                .isInstanceOf(EmailAlreadyExistsException.class);

        verify(userRepository).existsByEmail(EMAIL);
        verifyNoInteractions(passwordEncoder);
        verifyNoInteractions(mapper);
        verify(userRepository, never()).save(any(UserEntity.class));
    }
}
