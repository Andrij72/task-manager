package com.akul.taskmanager.mapper;

import com.akul.taskmanager.domain.UserEntity;
import com.akul.taskmanager.dto.TaskShortResponse;
import com.akul.taskmanager.dto.UserRequest;
import com.akul.taskmanager.dto.UserDetailResponse;
import com.akul.taskmanager.dto.UserResponse;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Mapper.java.
 *
 * @author Andrii Kulynych
 * @since 5/15/2026
 */
@Component
public class UserMapper {
    public UserEntity toEntity(UserRequest userRequest) {
        return UserEntity.builder()
                .name(userRequest.name())
                .email(userRequest.email())
                .build();
    }

    public UserResponse toDto(UserEntity userEntity) {
        return new UserResponse(
                userEntity.getId(),
                userEntity.getName(),
                userEntity.getEmail(),
                userEntity.getCreatedAt()
        );
    }

    public UserDetailResponse toUserDetailResponse(
            UserEntity userEntity,
            List<TaskShortResponse> tasks

    ) {
        return new UserDetailResponse(
                userEntity.getId(),
                userEntity.getName(),
                userEntity.getEmail(),
                tasks,
                userEntity.getCreatedAt()
        );
    }
}
