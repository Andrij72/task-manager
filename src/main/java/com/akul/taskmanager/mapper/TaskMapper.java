package com.akul.taskmanager.mapper;

import com.akul.taskmanager.domain.Status;
import com.akul.taskmanager.domain.TaskEntity;
import com.akul.taskmanager.domain.UserEntity;
import com.akul.taskmanager.dto.TaskRequest;
import com.akul.taskmanager.dto.TaskResponse;
import com.akul.taskmanager.dto.TaskShortResponse;
import org.springframework.stereotype.Component;

/**
 * TaskMapper.java.
 *
 * @author Andrii Kulynych
 * @since 5/24/2026
 */
@Component
public class TaskMapper {
    public TaskEntity toEntity(TaskRequest request, UserEntity user) {
        return TaskEntity.builder()
                .taskName(request.taskName())
                .status(Status.OPEN)
                .taskDescription(request.taskDescription())
                .user(user)
                .build();
    }

    public TaskResponse toDto(TaskEntity entity) {
        return new TaskResponse(
                entity.getId(),
                entity.getTaskName(),
                entity.getTaskDescription(),
                entity.getStatus().name(),
                entity.getUser().getId(),
                entity.getCreatedAt()
        );
    }

    public TaskShortResponse toShortDto(TaskEntity entity) {
        return new TaskShortResponse(
                entity.getId(),
                entity.getTaskName(),
                entity.getStatus().name()
        );
    }
}
