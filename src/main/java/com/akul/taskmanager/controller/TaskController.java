package com.akul.taskmanager.controller;

import com.akul.taskmanager.domain.enums.Status;
import com.akul.taskmanager.dto.request.TaskRequest;
import com.akul.taskmanager.dto.request.TaskUpdateRequest;
import com.akul.taskmanager.dto.response.TaskResponse;
import com.akul.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * TaskController.java.
 *
 * @author Andrii Kulynych
 * @since 5/19/2026
 */
@RestController
@RequestMapping("/api/v1/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    // CREATE task
    @PostMapping
    public ResponseEntity<TaskResponse> create(@RequestBody
                                               @Valid TaskRequest request,
                                               Authentication authentication) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(taskService.createTask(
                        request,
                        authentication.getName())
                );
    }

    // GET task by id
    @GetMapping("/{taskId}")
    public ResponseEntity<TaskResponse> getById(@PathVariable Long taskId,
                                                Authentication authentication) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(taskService.getById(
                        taskId, authentication.getName()
                ));
    }

    // UPDATE task
    @PutMapping("/{taskId}")
    public ResponseEntity<TaskResponse> update(
            @PathVariable Long taskId,
            @RequestBody @Valid TaskUpdateRequest request,
            Authentication authentication
    ) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(taskService.updateTask(
                        taskId,
                        request,
                        authentication.getName()
                ));
    }

    // DELETE task
    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> delete(
            @PathVariable Long taskId,
            Authentication authentication) {

        taskService.deleteTask(
                taskId,
                authentication.getName()
        );

        return ResponseEntity.noContent().build();
    }

    // GLOBAL SEARCH / FILTER
    @GetMapping
    public ResponseEntity<Page<TaskResponse>> getAll(
            @RequestParam(required = false)
            Status status,
            Authentication authentication,
            @PageableDefault(
                    page = 0,
                    size = 10)
            Pageable pageable
    ) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(taskService.getTasks(
                        authentication.getName(),
                        status,
                        pageable
                ));
    }

    @GetMapping("/recent")
    public ResponseEntity<Page<TaskResponse>> getRecentTasks(
            @RequestParam Status status,
            Authentication authentication,
            Pageable pageable
    ) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(taskService.getRecent(
                        status,
                        authentication.getName(),
                        pageable
                ));
    }
}
