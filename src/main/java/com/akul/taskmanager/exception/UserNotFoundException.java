package com.akul.taskmanager.exception;

/**
 * UserNotFoundException.java.
 *
 * @author Andrii Kulynych
 * @since 5/26/2026
 */
public class UserNotFoundException extends RuntimeException {

    private final Long userId;
    private final String email;

    public UserNotFoundException(Long userId) {
        super("User with id " + userId + " not found");
        this.userId = userId;
        this.email = null;
    }

    public UserNotFoundException(String email) {
        super("User with email " + email + " not found");
        this.userId = null;
        this.email = email;
    }

    public Long getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }
}
