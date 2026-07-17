package com.akul.taskmanager.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * TaskUpdateRequest.java.
 *
 * @author Andrii Kulynych
 * @since 6/13/2026
 */
public record TaskUpdateRequest(

        @NotNull
        @Positive
        Long taskId,

        @NotBlank
        @Size(max = 64)
        String taskName,

        @NotBlank
        @Size(max = 255)
        String taskDescription) {
}
