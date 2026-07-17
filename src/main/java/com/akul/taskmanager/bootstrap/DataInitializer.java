package com.akul.taskmanager.bootstrap;

import com.akul.taskmanager.domain.entity.TaskEntity;
import com.akul.taskmanager.domain.entity.UserEntity;
import com.akul.taskmanager.domain.enums.Role;
import com.akul.taskmanager.domain.enums.Status;
import com.akul.taskmanager.repository.TaskRepository;
import com.akul.taskmanager.repository.UserRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;

/**
 * DataInitializer.java.
 *
 * @author Andrii Kulynych
 * @since 7/4/2026
 */
@Component
public class DataInitializer implements ApplicationRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TaskRepository taskRepository;

    public DataInitializer(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           TaskRepository taskRepository
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.taskRepository = taskRepository;
    }

    @Override
    public void run(ApplicationArguments args) {

        if (!userRepository.existsByEmail("andrii@test.com")) {

            UserEntity admin = new UserEntity();
            admin.setName("Andrii");
            admin.setEmail("andrii@test.com");
            admin.setRole(Role.valueOf("ADMIN"));
            admin.setPassword(passwordEncoder.encode("andrii123"));
            admin.setCreatedAt(Instant.now());

            UserEntity user = new UserEntity();
            user.setName("John Doe");
            user.setEmail("john@test.com");
            user.setRole(Role.valueOf("USER"));
            user.setPassword(passwordEncoder.encode("john123"));
            user.setCreatedAt(Instant.now());

            userRepository.save(admin);
            userRepository.save(user);

            userRepository.saveAll(List.of(admin, user));

            TaskEntity task1 = new TaskEntity();
            task1.setTaskName("Setup project");
            task1.setTaskDescription("Create Spring Boot structure");
            task1.setStatus(Status.OPEN);
            task1.setUser(admin);


            TaskEntity task2 = new TaskEntity();
            task2.setTaskName("Write tests");
            task2.setTaskDescription("Add integration tests");
            task2.setStatus(Status.OPEN);
            task2.setUser(user);


            taskRepository.saveAll(
                    List.of(task1, task2)
            );

        }
    }
}
