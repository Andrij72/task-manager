package com.akul.taskmanager.exception;

/**
 * UserNotFoundException.java.
 *
 * @author Andrii Kulynych
 * @since 5/26/2026
 */
public class UserNotFoundException extends RuntimeException {

    private final Long userId;

    public UserNotFoundException(Long userId) {
        super("User with id " + userId + " not found");
        this.userId = userId;
    }

    public Long getUserId() {
        return userId;
    }
}
