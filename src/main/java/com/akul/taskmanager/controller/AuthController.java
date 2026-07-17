package com.akul.taskmanager.controller;

import com.akul.taskmanager.dto.request.LoginRequest;
import com.akul.taskmanager.dto.request.RefreshTokenRequest;
import com.akul.taskmanager.dto.response.AuthResponse;
import com.akul.taskmanager.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * AuthController.java. *
 */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest request) {

        return authService.login(
                request.email(),
                request.password());
    }

    @PostMapping("/refresh")
    public AuthResponse refresh(
            @RequestBody RefreshTokenRequest request) {

        return authService.refreshToken(
                request.refreshToken());
    }

    @PostMapping("/logout")
    public void logout(
            @RequestBody RefreshTokenRequest request) {

        authService.logout(
                request.refreshToken());
    }
}
