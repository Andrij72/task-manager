package com.akul.taskmanager.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * UserDto.java.
 *
 * @author Andrii Kulynych
 * @since 4/29/2026
 */
public record UserRequest(

        @NotBlank
        String name,

        @NotBlank
        @Email
        String email
) {}
