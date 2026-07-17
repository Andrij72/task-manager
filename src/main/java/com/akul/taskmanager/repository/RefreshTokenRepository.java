package com.akul.taskmanager.repository;

import com.akul.taskmanager.domain.entity.RefreshTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * RefreshTokenRepository.java.
 *
 * @author Andrii Kulynych
 * @since 7/12/2026
 */
public interface RefreshTokenRepository extends JpaRepository<RefreshTokenEntity, Long> {

    Optional<RefreshTokenEntity> findByToken(String token);

    void deleteByUser_Id(Long userId);
}
