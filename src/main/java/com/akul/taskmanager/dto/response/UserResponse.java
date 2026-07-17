package com.akul.taskmanager.dto.response;

import java.time.Instant;

/**
 * UserResponse.java.
 *
 * @author Andrii Kulynych
 * @since 5/20/2026
 */
public record UserResponse(
        Long id,
        String name,
        String email,
        Instant createdAt
) {}
