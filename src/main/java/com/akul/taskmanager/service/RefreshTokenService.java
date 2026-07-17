package com.akul.taskmanager.service;

import com.akul.taskmanager.domain.entity.RefreshTokenEntity;
import com.akul.taskmanager.domain.entity.UserEntity;
import com.akul.taskmanager.repository.RefreshTokenRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

/**
 * RefreshTokenService.java.
 *
 * @author Andrii Kulynych
 * @since 7/12/2026
 */
@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;

    @Value("${jwt.refresh-expiration}")
    private Duration refreshExpiration;

    @Transactional
    public RefreshTokenEntity createRefreshToken(UserEntity user) {
        Instant now = Instant.now();

        RefreshTokenEntity refreshToken = RefreshTokenEntity.builder()
                .token(UUID.randomUUID().toString())
                .user(user)
                .createdAt(now)
                .expiryDate(now.plus(refreshExpiration))
                .build();
        return refreshTokenRepository.save(refreshToken);
    }

    public RefreshTokenEntity findByToken(String token) {

        return refreshTokenRepository.findByToken(token)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Refresh token not found"
                        )
                );
    }

    @Transactional
    public RefreshTokenEntity verifyExpiration(RefreshTokenEntity token) {

        if (token.getExpiryDate().isBefore(Instant.now())) {

            refreshTokenRepository.delete(token);

            throw new RuntimeException(
                    "Refresh token expired"
            );
        }
        return token;
    }

    @Transactional
    public void deleteRefreshToken(String token) {
        refreshTokenRepository.findByToken(token)
        .ifPresent(refreshTokenRepository::delete);
    }
}
