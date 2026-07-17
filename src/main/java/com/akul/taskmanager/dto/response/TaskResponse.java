package com.akul.taskmanager.dto.response;

import java.time.Instant;

/**
 * TaskResponds.java.
 *
 * @author Andrii Kulynych
 * @since 5/1/2026
 */
public record TaskResponse(
        Long taskId,
        String taskName,
        String taskDescription,
        String status,
        Long userId,
        Instant createdAt
) {}
