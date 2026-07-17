package com.akul.taskmanager.dto.response;

import com.akul.taskmanager.dto.error.ErrorDetail;
import com.akul.taskmanager.exception.ErrorCode;

import java.util.List;

/**
 * ErrorResponse.java.
 *
 * @author Andrii Kulynych
 * @since 5/26/2026
 */
public record ErrorResponse(
        ErrorCode errorCode,
        String message,
        List<ErrorDetail> details
) {}