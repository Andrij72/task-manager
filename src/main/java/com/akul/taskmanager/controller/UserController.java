package com.akul.taskmanager.controller;

import com.akul.taskmanager.dto.response.UserDetailResponse;
import com.akul.taskmanager.dto.request.UserRequest;
import com.akul.taskmanager.dto.response.UserResponse;
import com.akul.taskmanager.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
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

    // GET user
    @GetMapping("/{userId}")
    public UserResponse getUser(@PathVariable Long userId) {
        return userService.getById(userId);
    }

    // GET user details (with tasks)
    @GetMapping("/{userId}/details")
    public UserDetailResponse getUserDetails(@PathVariable Long userId) {
        return userService.getUserWithTasks(userId);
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
    @PreAuthorize("hasRolle('ADMIN')")
    @DeleteMapping("/{userId}")
    public void delete(@PathVariable Long userId) {
        userService.deleteUser(userId);
    }
}
