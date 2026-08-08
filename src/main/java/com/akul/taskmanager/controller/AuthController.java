package com.akul.taskmanager.controller;

import com.akul.taskmanager.dto.request.LoginRequest;
import com.akul.taskmanager.dto.request.RefreshTokenRequest;
import com.akul.taskmanager.dto.request.RegisterRequest;
import com.akul.taskmanager.dto.response.AuthResponse;
import com.akul.taskmanager.dto.response.UserResponse;
import com.akul.taskmanager.service.AuthService;
import com.akul.taskmanager.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * AuthController.java. *
 */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserService userService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@RequestBody @Valid RegisterRequest request) {
        return userService.createUser(request);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginRequest request) {

        return ResponseEntity.status(HttpStatus.OK).body(
                authService.login(
                        request.email(),
                        request.password()
                ));
    }


    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(
            @RequestBody RefreshTokenRequest request) {

        return ResponseEntity.status(HttpStatus.OK).body(
                authService.refreshToken(
                        request.refreshToken()
                ));
    }

    @PostMapping("/logout")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void logout(
            @RequestBody RefreshTokenRequest request) {

        authService.logout(
                request.refreshToken());
    }
}
