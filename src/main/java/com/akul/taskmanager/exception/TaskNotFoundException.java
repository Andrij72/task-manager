package com.akul.taskmanager.exception;

/**
 * TaskNotFoundException.java.
 *
 * @author Andrii Kulynych
 * @since 6/17/2026
 */
public class TaskNotFoundException extends RuntimeException {

    private final Long userId;

    public TaskNotFoundException(Long userId) {
        super("Task for user with" + userId + "not found");
        this.userId = userId;

    }

    public Long getUserId() {
        return userId;
    }
}
