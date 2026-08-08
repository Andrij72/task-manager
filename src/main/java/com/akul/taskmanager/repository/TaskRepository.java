package com.akul.taskmanager.repository;

import com.akul.taskmanager.domain.enums.Status;
import com.akul.taskmanager.domain.entity.TaskEntity;
import com.akul.taskmanager.dto.response.TaskResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.nio.channels.FileChannel;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * TaskRepository.java.
 *
 * @author Andrii Kulynych
 * @since 5/1/2026
 */
@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, Long>,
        JpaSpecificationExecutor<TaskEntity> {

    // =====================================================
    // 1. DERIVED QUERIES
    // =====================================================
    Page<TaskEntity> findByStatus(Status status, Pageable pageable);

    Page<TaskEntity> findByUserId(Long userId, Pageable pageable);

    Page<TaskEntity> findByUserIdAndStatus(Long userId, Status status, Pageable pageable);

    List<TaskEntity> findByUserId(Long userId);

    // =====================================================
    // 2. JPQL / HQL
    // =====================================================

    @Query("""
                select t
                from TaskEntity t
                join fetch t.user
                where t.id = :id
            """)
    Optional<TaskEntity> findByIdWithUser(@Param("id") Long id);

    @Query("""
                select t
                from TaskEntity t
                where t.status = :status
                order by t.createdAt desc
            """)
    Page<TaskEntity> findRecentByStatus(@Param("status") Status status,
                                        Pageable pageable);

    @Query("""
                select count(t)
                from TaskEntity t
                where t.user.id = :userId
            """)
    long countByUserId(@Param("userId") Long userId);

    // =====================================================
    // 3. NATIVE SQL
    // =====================================================

    @Query(value = """
                select count(*)
                from tasks
                where status = :status
            """, nativeQuery = true)
    long countByStatusNative(@Param("status") String status);

    @Query(value = """
                select *
                from tasks
                where created_at between :start and :end
            """, nativeQuery = true)
    List<TaskEntity> findTasksCreatedBetweenNative(
            @Param("start") Instant start,
            @Param("end") Instant end
    );

    // =====================================================
    // 4. SPECIFICATION SUPPORT
    // =====================================================

    // provided by JpaSpecificationExecutor:
    // - findAll(Specification<T>, Pageable)
    // - findAll(Specification<T>)
    // - count(Specification<T>)

    // =====================================================
    // 5. OPTIONAL  CHECKS
    // =====================================================

    boolean existsByIdAndUserId(Long taskId, Long userId);

    Page<TaskEntity> findByUserEmail(
            String email,
            Pageable pageable
    );

    Page<TaskEntity> findByUserEmailAndStatus(
            String email,
            Status status,
            Pageable pageable
    );

    Optional<TaskEntity> findByIdAndUserEmail(
            Long id,
            String email
    );

    void deleteByIdAndUserEmail(Long taskId,
                                String email);

    Page<TaskEntity> findByStatusAndUserEmailOrderByCreatedAtDesc(
            Status status,
            String email,
            Pageable pageable
    );
}

