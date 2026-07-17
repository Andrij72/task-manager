package com.akul.taskmanager.controller;

import com.akul.taskmanager.domain.enums.Status;
import com.akul.taskmanager.dto.request.TaskRequest;
import com.akul.taskmanager.dto.response.TaskResponse;
import com.akul.taskmanager.dto.request.TaskUpdateRequest;
import com.akul.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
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
                                               @Valid TaskRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(taskService.createTask(request));
    }

    // GET task by id
    @GetMapping("/{taskId}")
    public TaskResponse getById(@PathVariable Long taskId) {
        return taskService.getById(taskId);
    }

    // UPDATE task
    @PutMapping("/{taskId}")
    public TaskResponse update(
            @PathVariable Long taskId,
            @RequestBody @Valid TaskUpdateRequest request
    ) {
        return taskService.updateTask(taskId, request);
    }

    // DELETE task
    @DeleteMapping("/{taskId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long taskId) {
        taskService.deleteTask(taskId);
    }

    // GLOBAL SEARCH / FILTER
    @GetMapping
    public Page<TaskResponse> getAll(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Status status,
            Pageable pageable
    ) {
        return taskService.getTasks(userId, status, pageable);
    }

    @GetMapping("/recent")
    public Page<TaskResponse> getRecentTasks(@RequestParam Status status,
                                             Pageable pageable) {
        return taskService.getRecent(status, pageable);
    }
}
