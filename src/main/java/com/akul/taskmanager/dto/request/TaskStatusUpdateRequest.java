package com.akul.taskmanager.dto.request;

import com.akul.taskmanager.domain.enums.Status;
import jakarta.validation.constraints.NotNull;

/**
 * TaskStatusUpdateRequest.java.
 *
 * @author Andrii Kulynych
 * @since 6/13/2026
 */
public record TaskStatusUpdateRequest(

        @NotNull
        Status status
) {}
