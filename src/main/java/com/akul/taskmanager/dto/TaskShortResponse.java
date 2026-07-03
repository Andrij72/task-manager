package com.akul.taskmanager.dto;

/**
 * TaskSchotResponse.java.
 *
 * @author Andrii Kulynych
 * @since 5/20/2026
 */
public record TaskShortResponse(
    Long id,
    String taskName,
    String status
) {}
