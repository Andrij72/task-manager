package com.akul.taskmanager.service;

import com.akul.taskmanager.domain.enums.Status;
import com.akul.taskmanager.domain.entity.TaskEntity;
import com.akul.taskmanager.domain.entity.UserEntity;
import com.akul.taskmanager.dto.request.TaskRequest;
import com.akul.taskmanager.dto.response.TaskResponse;
import com.akul.taskmanager.dto.request.TaskUpdateRequest;
import com.akul.taskmanager.exception.TaskNotFoundException;
import com.akul.taskmanager.exception.UserNotFoundException;
import com.akul.taskmanager.mapper.TaskMapper;
import com.akul.taskmanager.repository.TaskRepository;
import com.akul.taskmanager.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * TaskService.java.
 *
 * @author Andrii Kulynych
 * @since 6/13/2026
 */
@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final TaskMapper mapper;

    // =====================================================
    // CREATE
    // =====================================================
    public TaskResponse createTask(
            TaskRequest request,
            String email
    ) {

        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(email));

        TaskEntity task = TaskEntity.builder()
                .taskName(request.taskName())
                .taskDescription(request.taskDescription())
                .status(Status.OPEN)
                .user(user)
                .build();

        return mapper.toDto(taskRepository.save(task));
    }

    // =====================================================
    // GET BY ID
    // =====================================================
    public TaskResponse getById(Long taskId, String email) {
        TaskEntity task = taskRepository.findByIdAndUserEmail(taskId, email)
                .orElseThrow(() -> new TaskNotFoundException(taskId));
        return mapper.toDto(task);
    }

    // =====================================================
    // UPDATE
    // =====================================================
    @Transactional
    public TaskResponse updateTask(Long taskId, TaskUpdateRequest request, String email) {

        TaskEntity task = taskRepository.findByIdAndUserEmail(taskId, email)
                .orElseThrow(() -> new TaskNotFoundException(taskId));

        task.setTaskName(request.taskName());
        task.setTaskDescription(request.taskDescription());

        return mapper.toDto(taskRepository.save(task));
    }

    // =====================================================
    // DELETE
    // =====================================================
    @Transactional
    public void deleteTask(Long taskId, String email) {

        TaskEntity task = taskRepository.findByIdAndUserEmail(taskId, email)
                .orElseThrow(() -> new TaskNotFoundException(taskId));

        taskRepository.deleteByIdAndUserEmail(taskId, email);
    }

    // =====================================================
    // LIST (CLEAN VERSION)
    // =====================================================
    public Page<TaskResponse> getTasks(
            String email,
            Status status,
            Pageable pageable
    ) {

        if (email != null && status != null) {
            return taskRepository.findByUserEmailAndStatus(
                            email,
                            status,
                            pageable
                    )
                    .map(mapper::toDto);
        }

        if (email != null) {
            return taskRepository.findByUserEmail(email, pageable)
                    .map(mapper::toDto);
        }

        if (status != null) {
            return taskRepository.findByStatus(status, pageable)
                    .map(mapper::toDto);
        }

        return taskRepository.findAll(pageable)
                .map(mapper::toDto);
    }

    // =====================================================
    // RECENT
    // =====================================================
    public Page<TaskResponse> getRecent(Status status,
                                        String email,
                                        Pageable pageable) {
        return taskRepository.findByStatusAndUserEmailOrderByCreatedAtDesc(
                        status,
                        email,
                        pageable)
                .map(mapper::toDto);
    }

    // =====================================================
    // COUNT
    // =====================================================
    public long countByUser(Long userId) {

        return taskRepository.countByUserId(userId);
    }

    // =====================================================
    // INTERNAL
    // =====================================================
    public TaskEntity findByIdOrElse(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

}