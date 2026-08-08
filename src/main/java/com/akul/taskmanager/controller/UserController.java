package com.akul.taskmanager.controller;

import com.akul.taskmanager.dto.request.UserRequest;
import com.akul.taskmanager.dto.response.UserDetailResponse;
import com.akul.taskmanager.dto.response.UserResponse;
import com.akul.taskmanager.service.TaskService;
import com.akul.taskmanager.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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


    // =====================================================
    // CURRENT USER
    // =====================================================

    @GetMapping("/me")
    public ResponseEntity<UserResponse> getMe(
            Authentication authentication) {

        return ResponseEntity.ok(
                userService.getByEmail(
                        authentication.getName()
                )
        );
    }


    @GetMapping("/me/details")
    public ResponseEntity<UserDetailResponse> getMyDetails(
            Authentication authentication) {

        return ResponseEntity.ok(
                userService.getUserWithTasksByEmail(
                        authentication.getName()
                )
        );
    }


    @PutMapping("/me")
    public ResponseEntity<UserResponse> updateMyProfile(
            Authentication authentication,
            @RequestBody @Valid UserRequest request) {

        return ResponseEntity.ok(
                userService.updateMyProfile(
                        authentication.getName(),
                        request
                )
        );
    }


    // =====================================================
    // ADMIN USER MANAGEMENT
    // =====================================================

    @GetMapping("/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> getUser(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                userService.getById(userId)
        );
    }


    @GetMapping("/{userId}/details")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserDetailResponse> getUserDetails(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                userService.getUserWithTasks(userId)
        );
    }


    @GetMapping("/{userId}/tasks/count")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Long> countUserTasks(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                taskService.countByUser(userId)
        );
    }


    @PutMapping("/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> update(
            @PathVariable Long userId,
            @RequestBody @Valid UserRequest request) {

        return ResponseEntity.ok(
                userService.updateUser(
                        userId,
                        request
                )
        );
    }


    @DeleteMapping("/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(
            @PathVariable Long userId) {

        userService.deleteUser(userId);

        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }
}
