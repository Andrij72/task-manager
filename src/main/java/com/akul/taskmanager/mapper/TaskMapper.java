package com.akul.taskmanager.mapper;

import com.akul.taskmanager.domain.enums.Status;
import com.akul.taskmanager.domain.entity.TaskEntity;
import com.akul.taskmanager.domain.entity.UserEntity;
import com.akul.taskmanager.dto.request.TaskRequest;
import com.akul.taskmanager.dto.response.TaskResponse;
import com.akul.taskmanager.dto.response.TaskShortResponse;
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
