package com.akul.taskmanager.mapper;

import com.akul.taskmanager.domain.entity.UserEntity;
import com.akul.taskmanager.dto.response.TaskShortResponse;
import com.akul.taskmanager.dto.response.UserDetailResponse;
import com.akul.taskmanager.dto.response.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;


@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toDto(UserEntity userEntity);

    @Mapping(target = "tasks", source = "tasks")
    UserDetailResponse toUserDetailResponse(
            UserEntity userEntity,
            List<TaskShortResponse> tasks
    );
}
