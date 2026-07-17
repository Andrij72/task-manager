package com.akul.taskmanager.dto.request;

/**
 * LoginRequest.java.
 */
public record LoginRequest(
        String email,
        String password
) {}
