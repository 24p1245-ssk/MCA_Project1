package com.taskmanagement.controller;

import com.taskmanagement.service.DashboardService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    // ✅ FIX: Manual constructor (IMPORTANT)
    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getAdminDashboard() {
        return ResponseEntity.ok(dashboardService.getDashboardStats());
    }

    @GetMapping("/manager")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<?> getManagerDashboard(
            @AuthenticationPrincipal UserDetails userDetails) {

        Long managerId = getCurrentUserId(userDetails);
        return ResponseEntity.ok(dashboardService.getManagerDashboard(managerId));
    }

    @GetMapping("/user")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getUserDashboard(
            @AuthenticationPrincipal UserDetails userDetails) {

        Long userId = getCurrentUserId(userDetails);
        return ResponseEntity.ok(dashboardService.getUserDashboard(userId));
    }

    @GetMapping("/public")
    public ResponseEntity<?> getPublicStats() {
        return ResponseEntity.ok(dashboardService.getDashboardStats());
    }

    private Long getCurrentUserId(UserDetails userDetails) {
        return 1L; // placeholder (you can improve later)
    }
}