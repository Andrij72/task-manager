package com.akul.taskmanager.service;

import com.akul.taskmanager.domain.entity.TaskEntity;
import com.akul.taskmanager.domain.entity.UserEntity;
import com.akul.taskmanager.domain.enums.Status;
import com.akul.taskmanager.dto.request.TaskRequest;
import com.akul.taskmanager.dto.request.TaskUpdateRequest;
import com.akul.taskmanager.dto.response.TaskResponse;
import com.akul.taskmanager.exception.TaskNotFoundException;
import com.akul.taskmanager.exception.UserNotFoundException;
import com.akul.taskmanager.mapper.TaskMapper;
import com.akul.taskmanager.repository.TaskRepository;
import com.akul.taskmanager.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

/**
 * TaskServiceTest.java.
 *
 * @author Andrii Kulynych
 * @since 8/15/2026
 */
@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    private static final Long TASK_ID = 10L;
    private static final Long USER_ID = 1L;
    private static final String EMAIL = "andrii@test.com";

    private UserEntity createUser() {
        return UserEntity.builder()
                .id(USER_ID)
                .name("Andrii")
                .email(EMAIL)
                .build();
    }

    private TaskEntity createTask(UserEntity user) {
        return TaskEntity.builder()
                .id(TASK_ID)
                .taskName("Fix bug")
                .taskDescription("Fix NullPointerException")
                .status(Status.OPEN)
                .user(user)
                .build();
    }

    private TaskRequest createTaskRequest() {
        return new TaskRequest(
                "Fix bug",
                "Fix NullPointerException"
        );
    }

    private TaskResponse createTaskResponse() {
        return new TaskResponse(
                TASK_ID,
                "Fix bug",
                "Fix NullPointerException",
                "OPEN",
                USER_ID,
                null
        );
    }

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private TaskMapper taskMapper;

    @InjectMocks
    private TaskService taskService;

    @Test
    void shouldCreateTask() {

        TaskRequest request = createTaskRequest();
        UserEntity user = createUser();
        TaskEntity task = createTask(user);
        TaskResponse expectedTaskResponse = createTaskResponse();

        when(userRepository.findByEmail(EMAIL))
                .thenReturn(Optional.of(user));
        when(taskMapper.toEntity(request, user))
                .thenReturn(task);
        when(taskRepository.save(task))
                .thenReturn(task);
        when(taskMapper.toDto(task))
                .thenReturn(expectedTaskResponse);

        TaskResponse result = taskService.createTask(request, EMAIL);

        assertThat(result).isEqualTo(expectedTaskResponse);

        verify(userRepository).findByEmail(EMAIL);
        verify(taskMapper).toEntity(request, user);
        verify(taskRepository).save(task);
        verify(taskMapper).toDto(task);
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {

        TaskRequest request = createTaskRequest();

        when(userRepository.findByEmail(EMAIL))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> taskService.createTask(request, EMAIL))
                .isInstanceOf(UserNotFoundException.class);

        verify(userRepository).findByEmail(EMAIL);
        verifyNoInteractions(taskMapper);
        verifyNoInteractions(taskRepository);
    }

    @Test
    void shouldGetTaskById() {

        UserEntity user = createUser();
        TaskEntity taskEntity = createTask(user);
        TaskResponse expectedTaskResponse = createTaskResponse();

        when(taskRepository.findByIdAndUserEmail(TASK_ID, EMAIL))
                .thenReturn(Optional.of(taskEntity));
        when(taskMapper.toDto(taskEntity))
                .thenReturn(expectedTaskResponse);

        TaskResponse result = taskService.getById(TASK_ID, EMAIL);

        assertThat(result).isEqualTo(expectedTaskResponse);

        verify(taskRepository).findByIdAndUserEmail(TASK_ID, EMAIL);
        verify(taskMapper).toDto(taskEntity);
    }

    @Test
    void getById_shouldThrowExceptionWhenTaskNotFound() {

        when(taskRepository.findByIdAndUserEmail(TASK_ID, EMAIL))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                taskService.getById(TASK_ID, EMAIL)
        )
                .isInstanceOf(TaskNotFoundException.class);

        verify(taskRepository)
                .findByIdAndUserEmail(TASK_ID, EMAIL);

        verifyNoInteractions(taskMapper);
    }

    @Test
    void updateTask_shouldUpdateTask() {

        TaskUpdateRequest request = new TaskUpdateRequest(
                "Update task",
                "Fix NullPointerExceptions"
        );

        UserEntity user = createUser();
        TaskEntity task = createTask(user);
        TaskResponse expectedTaskResponse = createTaskResponse();

        when(taskRepository.findByIdAndUserEmail(TASK_ID, EMAIL))
                .thenReturn(Optional.of(task));
        when(taskRepository.save(task))
                .thenReturn(task);
        when(taskMapper.toDto(task))
                .thenReturn(expectedTaskResponse);

        TaskResponse result = taskService.updateTask(TASK_ID, request, EMAIL);

        assertThat(task.getTaskName()).isEqualTo("Update task");
        assertThat(task.getTaskDescription()).isEqualTo("Fix NullPointerExceptions");
        assertThat(result).isEqualTo(expectedTaskResponse);

        verify(taskRepository)
                .findByIdAndUserEmail(TASK_ID, EMAIL);
        verify(taskRepository).save(task);
        verify(taskMapper).toDto(task);
    }

    @Test
    void updateTask_shouldThrowExceptionWhenTaskNotFound() {

        TaskUpdateRequest request = new TaskUpdateRequest(
                "Update task",
                "Fix NullPointerExceptions"
        );

        when(taskRepository.findByIdAndUserEmail(TASK_ID, EMAIL))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                taskService.updateTask(TASK_ID, request, EMAIL)
        )
                .isInstanceOf(TaskNotFoundException.class);

        verify(taskRepository)
                .findByIdAndUserEmail(TASK_ID, EMAIL);

        verifyNoInteractions(taskMapper);
    }

    @Test
    void shouldDeleteTask() {

        UserEntity user = createUser();
        TaskEntity task = createTask(user);

        when(taskRepository.findByIdAndUserEmail(TASK_ID, EMAIL))
                .thenReturn(Optional.of(task));

        taskService.deleteTask(TASK_ID, EMAIL);

        verify(taskRepository)
                .findByIdAndUserEmail(TASK_ID, EMAIL);

        verify(taskRepository)
                .deleteByIdAndUserEmail(TASK_ID, EMAIL);
    }

    @Test
    void deleteTask_shouldThrowExceptionWhenTaskNotFound() {

        when(taskRepository.findByIdAndUserEmail(TASK_ID, EMAIL))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                taskService.deleteTask(TASK_ID, EMAIL)
        )
                .isInstanceOf(TaskNotFoundException.class);

        verify(taskRepository)
                .findByIdAndUserEmail(TASK_ID, EMAIL);

        verifyNoInteractions(taskMapper);
    }

    @Test
    void shouldGetTasksByUser() {

        UserEntity user = createUser();
        TaskEntity task = createTask(user);
        TaskResponse response = createTaskResponse();

        PageRequest pageable = PageRequest.of(0, 10);
        Page<TaskEntity> tasks = new PageImpl<>(List.of(task));

        when(taskRepository.findByUserEmail(EMAIL, pageable))
                .thenReturn(tasks);

        when(taskMapper.toDto(task))
                .thenReturn(response);

        Page<TaskResponse> result =
                taskService.getTasks(EMAIL, null, pageable);

        assertThat(result.getContent())
                .containsExactly(response);

        verify(taskRepository)
                .findByUserEmail(EMAIL, pageable);

        verify(taskMapper)
                .toDto(task);
    }

    @Test
    void shouldCountTasksByUser() {

        when(taskRepository.countByUserId(USER_ID))
                .thenReturn(2L);

        long result = taskService.countByUser(USER_ID);

        assertThat(result).isEqualTo(2L);

        verify(taskRepository)
                .countByUserId(USER_ID);
    }
}
