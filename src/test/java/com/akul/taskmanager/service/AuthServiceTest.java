package com.akul.taskmanager.service;

import com.akul.taskmanager.domain.entity.RefreshTokenEntity;
import com.akul.taskmanager.domain.entity.UserEntity;
import com.akul.taskmanager.dto.response.AuthResponse;
import com.akul.taskmanager.security.jwt.JwtService;
import com.akul.taskmanager.security.user.CustomUserDetails;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

/**
 * AuthServiceTest.java.
 *
 * @author Andrii Kulynych
 * @since 8/22/2026
 */
@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {

    private static final Long USER_ID = 1L;
    private static final String EMAIL = "andrii@test.com";

    private UserEntity newUserEntity() {
        return UserEntity.builder()
                .id(USER_ID)
                .name("Andrii")
                .email(EMAIL)
                .build();
    }

    private RefreshTokenEntity newRefreshToken() {
        return RefreshTokenEntity.builder()
                .token("refresh-token")
                .build();
    }

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private JwtService jwtService;

    @Mock
    private RefreshTokenService refreshTokenService;

    @InjectMocks
    private AuthService authService;

    @Test
    void login_shouldLoginSuccessfully() {

        String password = "12345678";

        UserEntity user = newUserEntity();
        CustomUserDetails userDetails = new CustomUserDetails(user);
        Authentication authentication = mock(Authentication.class);
        RefreshTokenEntity refreshToken = newRefreshToken();

        when(authenticationManager.authenticate(any(
                UsernamePasswordAuthenticationToken.class)))
                .thenReturn(authentication);
        when(authentication.getPrincipal())
                .thenReturn(userDetails);

        when(jwtService.generateToken(userDetails))
                .thenReturn("access-token");
        when(refreshTokenService.createRefreshToken(user))
                .thenReturn(refreshToken);

        AuthResponse result =
                authService.login(EMAIL, password);

        assertThat(result).isNotNull();
        assertThat(result.accessToken())
                .isEqualTo("access-token");
        assertThat(result.refreshToken())
                .isEqualTo(refreshToken.getToken());

        verify(authenticationManager)
                .authenticate(any(
                        UsernamePasswordAuthenticationToken.class));

        verify(jwtService)
                .generateToken(userDetails);

        verify(refreshTokenService)
                .createRefreshToken(user);

    }

    @Test
    void refreshToken_shouldRefreshSuccessfully() {

        String token = "refresh-token";

        UserEntity user = newUserEntity();

        RefreshTokenEntity refreshToken = newRefreshToken();
        refreshToken.setUser(user);

        when(refreshTokenService.findByToken(token))
                .thenReturn(refreshToken);

        when(jwtService.generateToken(any(CustomUserDetails.class)))
                .thenReturn("new-access-token");

        AuthResponse result =
                authService.refreshToken(token);

        assertThat(result).isNotNull();
        assertThat(result.accessToken())
                .isEqualTo("new-access-token");
        assertThat(result.refreshToken())
                .isEqualTo("refresh-token");

        verify(refreshTokenService)
                .findByToken(token);

        verify(refreshTokenService)
                .verifyExpiration(refreshToken);

        verify(jwtService)
                .generateToken(any(CustomUserDetails.class));
    }

    @Test
    void refreshToken_shouldThrowExceptionWhenTokenNotFound() {

        String token = "invalid-token";

        when(refreshTokenService.findByToken(token))
                .thenThrow(new RuntimeException("Refresh token not found"));

        assertThatThrownBy(() ->
                authService.refreshToken(token)
        )
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Refresh token not found");

        verify(refreshTokenService)
                .findByToken(token);

        verifyNoInteractions(jwtService);
    }

    @Test
    void refreshToken_shouldThrowExceptionWhenTokenExpired() {

        String token = "expired-token";

        UserEntity user = newUserEntity();

        RefreshTokenEntity refreshToken = newRefreshToken();
        refreshToken.setUser(user);

        when(refreshTokenService.findByToken(token))
                .thenReturn(refreshToken);

        when(refreshTokenService.verifyExpiration(refreshToken))
                .thenThrow(new RuntimeException("Refresh token expired"));

        assertThatThrownBy(() ->
                authService.refreshToken(token)
        )
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Refresh token expired");

        verify(refreshTokenService)
                .findByToken(token);

        verify(refreshTokenService)
                .verifyExpiration(refreshToken);

        verifyNoInteractions(jwtService);
    }

    @Test
    void logout_shouldDeleteRefreshToken() {

        String token = "refresh-token";

        authService.logout(token);

        verify(refreshTokenService)
                .deleteRefreshToken(token);
    }
}
