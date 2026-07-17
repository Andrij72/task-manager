package com.akul.taskmanager.service;

import com.akul.taskmanager.domain.entity.RefreshTokenEntity;
import com.akul.taskmanager.domain.entity.UserEntity;
import com.akul.taskmanager.dto.response.AuthResponse;
import com.akul.taskmanager.security.jwt.JwtService;
import com.akul.taskmanager.security.user.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

/**
 * AuthService.java.
 *
 * @author Andrii Kulynych
 * @since 7/4/2026
 */
@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    public AuthResponse login(String email, String password) {

        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, password)
        );

       CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();

        UserEntity user = userDetails.getUser();

        String accessToken = jwtService.generateToken(userDetails);

        RefreshTokenEntity refreshToken = refreshTokenService.createRefreshToken(user);

        return new AuthResponse(
                accessToken,
                refreshToken.getToken()
        );
    }

    public AuthResponse refreshToken(String token) {

        RefreshTokenEntity refreshToken =
                refreshTokenService.findByToken(token);


        refreshTokenService.verifyExpiration(refreshToken);


        UserEntity user =
                refreshToken.getUser();


        CustomUserDetails userDetails =
                new CustomUserDetails(user);


        String accessToken =
                jwtService.generateToken(userDetails);


        return new AuthResponse(
                accessToken,
                refreshToken.getToken()
        );
    }


    public void logout(String token) {

        refreshTokenService.deleteRefreshToken(token);
    }
}
