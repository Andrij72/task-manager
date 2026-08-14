package com.akul.taskmanager.mapper;

import com.akul.taskmanager.domain.entity.TaskEntity;
import com.akul.taskmanager.domain.entity.UserEntity;
import com.akul.taskmanager.dto.request.TaskRequest;
import com.akul.taskmanager.dto.response.TaskResponse;
import com.akul.taskmanager.dto.response.TaskShortResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * TaskMapper.java.
 *
 * @author Andrii Kulynych
 * @since 5/24/2026
 */
@Mapper(componentModel = "spring")
public interface TaskMapper {
    @Mapping(source = "id", target = "taskId")
    @Mapping(source = "user.id", target = "userId")
    TaskResponse toDto(TaskEntity taskEntity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "status", constant = "OPEN")
    @Mapping(target = "user", source = "user")
    TaskEntity toEntity(TaskRequest request, UserEntity user);

    TaskShortResponse toShortDto(TaskEntity entity);
}
