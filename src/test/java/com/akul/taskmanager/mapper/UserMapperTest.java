package com.akul.taskmanager.mapper;

import com.akul.taskmanager.domain.entity.UserEntity;
import com.akul.taskmanager.domain.enums.Role;
import com.akul.taskmanager.dto.response.TaskShortResponse;
import com.akul.taskmanager.dto.response.UserDetailResponse;
import com.akul.taskmanager.dto.response.UserResponse;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class UserMapperTest {

    private final UserMapper mapper = Mappers.getMapper(UserMapper.class);

    @Test
    void shouldMapEntityToResponse() {

        Instant createdAt = Instant.now();

        UserEntity userEntity = UserEntity.builder()
                .id(1L)
                .email("andrii@test.com")
                .name("Andrii")
                .role(Role.ADMIN)
                .password("encoded-password")
                .createdAt(createdAt)
                .build();

        UserResponse result = mapper.toDto(userEntity);

        assertThat(result).isNotNull();
        assertThat(result.id()).isEqualTo(1L);
        assertThat(result.email()).isEqualTo("andrii@test.com");
        assertThat(result.name()).isEqualTo("Andrii");
        assertThat(result.createdAt()).isEqualTo(createdAt);
    }

    @Test
    void shouldMapUserEntityAndTasksToUserDetailResponse() {
        // given
        UserEntity user = UserEntity.builder()
                .id(1L)
                .name("Andrii")
                .email("andrii@test.com")
                .build();

        List<TaskShortResponse> tasks = List.of(
                new TaskShortResponse(
                        10L,
                        "Learn Java",
                        "OPEN"
                )
        );

        UserDetailResponse result =
                mapper.toUserDetailResponse(user, tasks);

        assertThat(result).isNotNull();
        assertThat(result.id()).isEqualTo(1L);
        assertThat(result.name()).isEqualTo("Andrii");
        assertThat(result.email()).isEqualTo("andrii@test.com");
        assertThat(result.tasks()).containsExactlyElementsOf(tasks);
    }
}
