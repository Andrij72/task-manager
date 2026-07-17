package com.akul.taskmanager.dto.response;

/**
 * AuthResponse.java.
 *
 * @author Andrii Kulynych
 * @since 7/13/2026
 */
public record AuthResponse(
        String accessToken,
        String refreshToken
) {
}
