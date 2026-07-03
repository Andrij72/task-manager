package com.akul.taskmanager.exception;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * EmailAlreadyExistsException.java.
 *
 * @author Andrii Kulynych
 * @since 6/9/2026
 */
public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException(String email) {
        super("Email already exists: " + email);
    }
}
