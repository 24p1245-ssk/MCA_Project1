package com.taskmanagement.controller;

import com.taskmanagement.dto.ApiResponse;
import com.taskmanagement.model.Task;
import com.taskmanagement.service.TaskService;
import com.taskmanagement.service.DashboardService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
@PreAuthorize("hasRole('USER')")
public class UserController {

    private final TaskService taskService;
    private final DashboardService dashboardService;

    // ✅ Constructor Injection
    public UserController(TaskService taskService,
                          DashboardService dashboardService) {
        this.taskService = taskService;
        this.dashboardService = dashboardService;
    }

    // ✅ Get logged-in user's tasks
    @GetMapping("/tasks")
    public ResponseEntity<?> getMyTasks(@AuthenticationPrincipal UserDetails userDetails) {
        Long userId = getCurrentUserId(userDetails);
        List<Task> tasks = taskService.getUserTasks(userId);
        return ResponseEntity.ok(tasks);
    }

    // ✅ Get task details
    @GetMapping("/tasks/{taskId}")
    public ResponseEntity<?> getTaskDetails(@PathVariable Long taskId) {
        Task task = taskService.getTaskById(taskId);
        return ResponseEntity.ok(task);
    }

    // ✅ FIXED: Update task status
    @PutMapping("/tasks/{taskId}/status")
    public ResponseEntity<?> updateTaskStatus(
            @PathVariable Long taskId,
            @RequestParam String status,
            @AuthenticationPrincipal UserDetails userDetails) {

        Long userId = getCurrentUserId(userDetails);

        // 🔥 FIX: call correct service method
        Task task = taskService.updateStatus(taskId, status);

        return ResponseEntity.ok(
                new ApiResponse(true, "Task status updated successfully", task)
        );
    }

    // ✅ Dashboard
    @GetMapping("/dashboard")
    public ResponseEntity<?> getUserDashboard(@AuthenticationPrincipal UserDetails userDetails) {
        Long userId = getCurrentUserId(userDetails);
        Map<String, Object> dashboard = dashboardService.getUserDashboard(userId);
        return ResponseEntity.ok(dashboard);
    }

    // ⚠️ Dummy method (replace later with JWT logic)
    private Long getCurrentUserId(UserDetails userDetails) {
        return 1L;
    }
}