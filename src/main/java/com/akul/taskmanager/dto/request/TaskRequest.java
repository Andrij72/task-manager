package com.akul.taskmanager.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * TaskDto.java.
 *
 * @author Andrii Kulynych
 * @since 4/29/2026
 */
public record TaskRequest(

        @NotBlank
        @Size(max = 64)
        String taskName,

        @NotBlank
        @Size(max = 255)
        String taskDescription,

        @NotNull
        Long userId
) {
}
