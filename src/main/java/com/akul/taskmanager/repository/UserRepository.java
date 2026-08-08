package com.akul.taskmanager.repository;

import com.akul.taskmanager.domain.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * UserRepository.java.
 *
 * @author Andrii Kulynych
 * @since 5/15/2026
 */
@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByEmail(String email);

    boolean existsByEmail(String email);


    @Query(""" 
            select distinct u
            from UserEntity u
            left join fetch u.tasks
                       WHERE u.email = :email
            """)
    Optional<UserEntity> findByEmailWithTasks(
            @Param("email") String email);
}
