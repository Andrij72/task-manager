package com.akul.taskmanager.controller;

import com.akul.taskmanager.dto.response.UserDetailResponse;
import com.akul.taskmanager.dto.request.UserRequest;
import com.akul.taskmanager.dto.response.UserResponse;
import com.akul.taskmanager.mapper.UserMapper;
import com.akul.taskmanager.service.TaskService;
import com.akul.taskmanager.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * UserController.java.
 *
 * @author Andrii Kulynych
 * @since 5/13/2026
 */
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final TaskService taskService;

    // GET user for current user
    @GetMapping("/me")
    public UserResponse getMe(Authentication authentication) {

        return userService.getByEmail(
                authentication.getName()
        );
    }
    // GET user for Admin
    @GetMapping("/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse getUser(
            @PathVariable Long userId) {

        return userService.getById(userId);
    }
    // GET user details (with tasks) for Admin
    @GetMapping("/{userId}/details")
    @PreAuthorize("hasRole('ADMIN')")
    public UserDetailResponse getUserDetails(
            @PathVariable Long userId) {

        return userService.getUserWithTasks(userId);
    }

    // GET current user details (with tasks)
    @GetMapping("/me/details")
    public UserDetailResponse getMyDetails(
            Authentication authentication) {

        return userService.getUserWithTasksByEmail(
                authentication.getName()
        );
    }

    //GET count tasks for Admin
    @GetMapping("/{userId}/tasks/count")
    @PreAuthorize("hasRole('ADMIN')")
    public long countUserTasks(
            @PathVariable Long userId) {

        return taskService.countByUser(userId);
    }
    // CREATE user
    @PostMapping
    public UserResponse create(@RequestBody @Valid UserRequest request) {
        return userService.createUser(request);
    }

    // UPDATE user
    @PutMapping("/{userId}")
    public UserResponse update(
            @PathVariable Long userId,
            @RequestBody @Valid UserRequest request
    ) {
        return userService.updateUser(userId, request);
    }

    // DELETE user
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{userId}")
    public void delete(@PathVariable Long userId) {
        userService.deleteUser(userId);
    }
}
