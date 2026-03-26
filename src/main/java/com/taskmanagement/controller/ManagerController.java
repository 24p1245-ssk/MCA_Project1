package com.taskmanagement.controller;

import com.taskmanagement.dto.ApiResponse;
import com.taskmanagement.dto.TaskDTO;
import com.taskmanagement.model.Task;
import com.taskmanagement.service.ManagerService;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid; // ✅ FIXED

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/manager")
@PreAuthorize("hasRole('MANAGER')")
public class ManagerController {

    private final ManagerService managerService;

    // ✅ Constructor instead of Lombok
    public ManagerController(ManagerService managerService) {
        this.managerService = managerService;
    }

    @PostMapping("/tasks")
    public ResponseEntity<?> createTask(@Valid @RequestBody TaskDTO taskDTO,
                                        @AuthenticationPrincipal UserDetails userDetails) {
        Long managerId = getCurrentUserId(userDetails);
        Task task = managerService.createTask(taskDTO, managerId);
        return ResponseEntity.ok(new ApiResponse(true, "Task created successfully", task));
    }

    @PutMapping("/tasks/{taskId}")
    public ResponseEntity<?> updateTask(@PathVariable Long taskId,
                                        @Valid @RequestBody TaskDTO taskDTO) {
        Task task = managerService.updateTask(taskId, taskDTO);
        return ResponseEntity.ok(new ApiResponse(true, "Task updated successfully", task));
    }

    @PutMapping("/tasks/{taskId}/assign/{userId}")
    public ResponseEntity<?> assignTask(@PathVariable Long taskId,
                                        @PathVariable Long userId) {
        Task task = managerService.assignTask(taskId, userId);
        return ResponseEntity.ok(new ApiResponse(true, "Task assigned successfully", task));
    }

    @GetMapping("/tasks")
    public ResponseEntity<?> getTeamTasks(@AuthenticationPrincipal UserDetails userDetails) {
        Long managerId = getCurrentUserId(userDetails);
        List<Task> tasks = managerService.getTeamTasks(managerId);
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/tasks/filter")
    public ResponseEntity<?> filterTasks(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(required = false) String priority,
            @RequestParam(required = false) String status,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime deadline) {

        Long managerId = getCurrentUserId(userDetails);
        List<Task> tasks = managerService.filterTasks(managerId, priority, status, deadline);
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/dashboard/productivity")
    public ResponseEntity<?> getTeamProductivity(@AuthenticationPrincipal UserDetails userDetails) {
        Long managerId = getCurrentUserId(userDetails);
        Map<String, Object> productivity = managerService.getTeamProductivity(managerId);
        return ResponseEntity.ok(productivity);
    }

    private Long getCurrentUserId(UserDetails userDetails) {
        // TODO: Replace with actual logic
        return 1L;
    }
}