package com.akul.taskmanager.dto.error;

/**
 * FieldError.java.
 *
 * @author Andrii Kulynych
 * @since 6/16/2026
 */
public record ErrorDetail(
        String field,
        String issue
) {}
