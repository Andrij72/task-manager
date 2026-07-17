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
    public TaskResponse createTask(TaskRequest request) {

        UserEntity user = userRepository.findById(request.userId())
                .orElseThrow(() -> new UserNotFoundException(request.userId()));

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
    public TaskResponse getById(Long id) {
        return mapper.toDto(findByIdOrElse(id));
    }

    // =====================================================
    // UPDATE
    // =====================================================
    @Transactional
    public TaskResponse updateTask(Long id, TaskUpdateRequest request) {

        TaskEntity task = findByIdOrElse(id);

        task.setTaskName(request.taskName());
        task.setTaskDescription(request.taskDescription());

        return mapper.toDto(taskRepository.save(task));
    }

    // =====================================================
    // DELETE
    // =====================================================
    @Transactional
    public void deleteTask(Long id) {
        taskRepository.delete(findByIdOrElse(id));
    }

    // =====================================================
    // LIST (CLEAN VERSION)
    // =====================================================
    public Page<TaskResponse> getTasks(Long userId, Status status, Pageable pageable) {

        if (userId != null && status != null) {
            return taskRepository.findByUserIdAndStatus(userId, status, pageable)
                    .map(mapper::toDto);
        }

        if (userId != null) {
            return taskRepository.findByUserId(userId, pageable)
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
    public List<TaskResponse> getRecent(Status status) {
        return taskRepository.findRecentByStatus(status)
                .stream()
                .map(mapper::toDto)
                .toList();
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