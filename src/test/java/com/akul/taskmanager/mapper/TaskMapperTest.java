package com.akul.taskmanager.mapper;

import com.akul.taskmanager.domain.entity.TaskEntity;
import com.akul.taskmanager.domain.entity.UserEntity;
import com.akul.taskmanager.domain.enums.Status;
import com.akul.taskmanager.dto.request.TaskRequest;
import com.akul.taskmanager.dto.response.TaskResponse;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;


public class TaskMapperTest {

    private final TaskMapper mapper = Mappers.getMapper(TaskMapper.class);

    @Test
    void shouldMapRequestToEntity() {
        UserEntity userEntity = UserEntity.builder()
                .id(1L)
                .name("Andrii")
                .email("andrii@test.com")
                .build();

        TaskRequest taskRequest = new TaskRequest(
                "Learn Java",
                "Prepare for interview"
        );

        TaskEntity result = mapper.toEntity(taskRequest, userEntity);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isNull();
        assertThat(result.getTaskName()).isEqualTo("Learn Java");
        assertThat(result.getTaskDescription()).isEqualTo("Prepare for interview");
        assertThat(result.getUser()).isEqualTo(userEntity);
        assertThat(result.getStatus()).isEqualTo(Status.OPEN);
        assertThat(result.getCreatedAt()).isNull();
    }

    @Test
    void shouldMapEntityToResponse() {

        UserEntity user = UserEntity.builder()
                .id(1L)
                .name("Andrii")
                .email("andrii@test.com")
                .build();

        Instant createdAt = Instant.now();

        TaskEntity taskEntity = TaskEntity.builder()
                .id(10L)
                .taskName("Learn Java")
                .taskDescription("Prepare for interview")
                .user(user)
                .status(Status.OPEN)
                .createdAt(createdAt)
                .build();

        TaskResponse result = mapper.toDto(taskEntity);

        assertThat(result).isNotNull();
        assertThat(result.taskId()).isEqualTo(10L);
        assertThat(result.taskName()).isEqualTo("Learn Java");
        assertThat(result.taskDescription()).isEqualTo("Prepare for interview");
        assertThat(result.status()).isEqualTo("OPEN");
        assertThat(result.userId()).isEqualTo(1L);
        assertThat(result.createdAt()).isEqualTo(createdAt);
    }

}