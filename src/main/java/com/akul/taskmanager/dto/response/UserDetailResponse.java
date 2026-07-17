package com.akul.taskmanager.dto.response;

import java.time.Instant;
import java.util.List;

/**
 * UserResponce.java.
 *
 * @author Andrii Kulynych
 * @since 5/1/2026
 */
public record UserDetailResponse(
        Long id,
        String name,
        String email,
        List<TaskShortResponse> tasks,
        Instant createdAt
) {}