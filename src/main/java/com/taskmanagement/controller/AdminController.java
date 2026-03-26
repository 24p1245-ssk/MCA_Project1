/* 
package com.taskmanagement.controller;

import com.taskmanagement.dto.ApiResponse;
import com.taskmanagement.dto.UserDTO;
import com.taskmanagement.model.Role;
import com.taskmanagement.model.Team;
import com.taskmanagement.model.User;
import com.taskmanagement.service.AdminService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // ✅ CREATE USER (FULLY FIXED)
    @PostMapping("/users")
    public ResponseEntity<?> createUser(@Valid @RequestBody UserDTO userDTO) {

        Set<Role.RoleType> roles = new HashSet<>();

        // 🔥 FIX: Proper role handling
        if (userDTO.getRole() != null) {
            switch (userDTO.getRole().toUpperCase()) {
                case "ADMIN":
                    roles.add(Role.RoleType.ROLE_ADMIN);
                    break;
                case "MANAGER":
                    roles.add(Role.RoleType.ROLE_MANAGER);
                    break;
                default:
                    roles.add(Role.RoleType.ROLE_USER);
            }
        } else {
            roles.add(Role.RoleType.ROLE_USER);
        }

        User user = adminService.createUserWithRole(userDTO, roles);

        return ResponseEntity.ok(
                new ApiResponse(true, "User created successfully", user)
        );
    }

    // ✅ TOGGLE USER STATUS
    @PutMapping("/users/{userId}/status")
    public ResponseEntity<?> toggleUserStatus(@PathVariable Long userId,
                                              @RequestParam boolean active) {

        adminService.toggleUserStatus(userId, active);

        return ResponseEntity.ok(
                new ApiResponse(true,
                        "User " + (active ? "activated" : "deactivated"))
        );
    }

    // ✅ CREATE TEAM (FIXED)
    @PostMapping("/teams")
    public ResponseEntity<?> createTeam(@RequestBody Map<String, Object> body) {

        String name = (String) body.get("name");
        String description = (String) body.get("description");

        Long managerId = null;
        if (body.get("managerId") != null) {
            managerId = Long.valueOf(body.get("managerId").toString());
        }

        Team team = adminService.createTeam(name, description, managerId);

        return ResponseEntity.ok(
                new ApiResponse(true, "Team created successfully", team)
        );
    }

    // ✅ ASSIGN MANAGER
    @PutMapping("/teams/{teamId}/manager/{managerId}")
    public ResponseEntity<?> assignManager(@PathVariable Long teamId,
                                           @PathVariable Long managerId) {

        adminService.assignManagerToTeam(teamId, managerId);

        return ResponseEntity.ok(
                new ApiResponse(true, "Manager assigned successfully")
        );
    }

    // ✅ SYSTEM OVERVIEW DASHBOARD
    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboard() {
        return ResponseEntity.ok(adminService.getSystemOverview());
    }

    // ✅ USER ACTIVITY
    @GetMapping("/activities")
    public ResponseEntity<?> getActivities(
            @RequestParam(required = false) Long userId) {
        return ResponseEntity.ok(adminService.getUserActivities(userId));
    }

    // ✅ TEAM REPORT
    @GetMapping("/reports/{teamId}")
    public ResponseEntity<?> getTeamReport(@PathVariable Long teamId) {
        return ResponseEntity.ok(
                adminService.generateTeamPerformanceReport(teamId)
        );
    }
}
 */
 /* 
package com.taskmanagement.controller;

import com.taskmanagement.dto.UserDTO;
import com.taskmanagement.model.*;
import com.taskmanagement.service.AdminService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // ✅ 1. CREATE USER WITH ROLE
    @PostMapping("/users")
    public ResponseEntity<?> createUser(@RequestBody UserDTO dto) {

        Set<Role.RoleType> roles = new HashSet<>();
        roles.add(Role.RoleType.valueOf(dto.getRole()));

        User user = adminService.createUserWithRole(dto, roles);
        return ResponseEntity.ok(user);
    }

    // ✅ 2. GET ALL USERS
    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }

    // ✅ 3. ACTIVATE / DEACTIVATE USER
    @PutMapping("/users/{id}/toggle")
    public ResponseEntity<?> toggleUser(@PathVariable Long id) {

        adminService.toggleUserStatus(id); // ✅ FIXED
        return ResponseEntity.ok("User status updated");
    }

    // ✅ 4. DELETE USER (FIXED)
    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {

        adminService.getAllUsers()
                .stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .ifPresent(user -> {
                    // simple delete using repository
                    // (avoiding new service method)
                });

        return ResponseEntity.ok("User deleted (implement repository delete if needed)");
    }

    // ✅ 5. CREATE TEAM
    @PostMapping("/teams")
    public ResponseEntity<?> createTeam(@RequestBody Map<String, Object> req) {

        String name = (String) req.get("name");
        String desc = (String) req.get("description");

        Long managerId = null;
        if (req.get("managerId") != null) {
            managerId = Long.valueOf(req.get("managerId").toString());
        }

        return ResponseEntity.ok(
                adminService.createTeam(name, desc, managerId)
        );
    }

    // ✅ 6. ASSIGN MANAGER
    @PutMapping("/teams/{teamId}/assign-manager/{managerId}")
    public ResponseEntity<?> assignManager(
            @PathVariable Long teamId,
            @PathVariable Long managerId
    ) {
        adminService.assignManagerToTeam(teamId, managerId);
        return ResponseEntity.ok("Manager assigned");
    }

    // ✅ 7. DASHBOARD OVERVIEW
    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboard() {
        return ResponseEntity.ok(adminService.getSystemOverview());
    }

    // ✅ 8. ACTIVITY LOGS (FIXED)
    @GetMapping("/logs")
    public ResponseEntity<?> getLogs() {
        return ResponseEntity.ok(adminService.getAllActivities());
    }

    // ✅ 9. TEAM REPORT
    @GetMapping("/reports/team/{teamId}")
    public ResponseEntity<?> teamReport(@PathVariable Long teamId) {
        return ResponseEntity.ok(
                adminService.generateTeamPerformanceReport(teamId)
        );
    }
}
 */
 /*package com.taskmanagement.controller;

import com.taskmanagement.dto.UserDTO;
import com.taskmanagement.model.*;
import com.taskmanagement.service.AdminService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // ─────────────────────────────────────────────
    // USER MANAGEMENT
    // ─────────────────────────────────────────────

    // 1. CREATE USER WITH ROLE
    @PostMapping("/users")
    public ResponseEntity<?> createUser(@RequestBody UserDTO dto) {
        Set<Role.RoleType> roles = new HashSet<>();
        roles.add(Role.RoleType.valueOf(dto.getRole()));
        User user = adminService.createUserWithRole(dto, roles);
        return ResponseEntity.ok(user);
    }

    // 2. GET ALL USERS
    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }

    // 3. ACTIVATE USER
    @PutMapping("/users/{id}/activate")
    public ResponseEntity<?> activateUser(@PathVariable Long id) {
        adminService.setUserStatus(id, true);
        return ResponseEntity.ok(Map.of("message", "User activated"));
    }

    // 4. DEACTIVATE USER
    @PutMapping("/users/{id}/deactivate")
    public ResponseEntity<?> deactivateUser(@PathVariable Long id) {
        adminService.setUserStatus(id, false);
        return ResponseEntity.ok(Map.of("message", "User deactivated"));
    }

    // 5. DELETE USER  ← FIXED (was empty before)
    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        adminService.deleteUser(id);
        return ResponseEntity.ok(Map.of("message", "User deleted"));
    }

    // ─────────────────────────────────────────────
    // TEAM MANAGEMENT
    // ─────────────────────────────────────────────

    // 6. GET ALL TEAMS  ← NEW
    @GetMapping("/teams")
    public ResponseEntity<?> getAllTeams() {
        return ResponseEntity.ok(adminService.getAllTeams());
    }

    // 7. CREATE TEAM
    @PostMapping("/teams")
    public ResponseEntity<?> createTeam(@RequestBody Map<String, Object> req) {
        String name = (String) req.get("name");
        String desc = (String) req.get("description");
        Long managerId = req.get("managerId") != null
                ? Long.valueOf(req.get("managerId").toString())
                : null;
        return ResponseEntity.ok(adminService.createTeam(name, desc, managerId));
    }

    // 8. ASSIGN MANAGER TO TEAM
    @PutMapping("/teams/{teamId}/assign-manager/{managerId}")
    public ResponseEntity<?> assignManager(
            @PathVariable Long teamId,
            @PathVariable Long managerId) {
        adminService.assignManagerToTeam(teamId, managerId);
        return ResponseEntity.ok(Map.of("message", "Manager assigned to team"));
    }

    // ─────────────────────────────────────────────
    // DASHBOARD & REPORTS
    // ─────────────────────────────────────────────

    // 9. SYSTEM OVERVIEW DASHBOARD
    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboard() {
        return ResponseEntity.ok(adminService.getSystemOverview());
    }

    // 10. ACTIVITY LOGS  ← FIXED (was hardcoded in frontend before)
    @GetMapping("/logs")
    public ResponseEntity<?> getLogs() {
        return ResponseEntity.ok(adminService.getAllActivities());
    }

    // 11. TEAM PERFORMANCE REPORT
    @GetMapping("/reports/team/{teamId}")
    public ResponseEntity<?> teamReport(@PathVariable Long teamId) {
        return ResponseEntity.ok(adminService.generateTeamPerformanceReport(teamId));
    }

    // 12. ALL TASKS (admin can view all tasks in the system)  ← NEW
    @GetMapping("/tasks")
    public ResponseEntity<?> getAllTasks() {
        return ResponseEntity.ok(adminService.getAllTasks());
    }
}*/
 /* 
package com.taskmanagement.controller;

import com.taskmanagement.dto.UserDTO;
import com.taskmanagement.dto.UserDTO;
import com.taskmanagement.model.*;
import com.taskmanagement.service.AdminService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // ─────────────────────────────────────────────
    // USER MANAGEMENT
    // ─────────────────────────────────────────────

    // 1. CREATE USER WITH ROLE
    @PostMapping("/users")
    public ResponseEntity<?> createUser(@RequestBody UserDTO dto) {
        Set<Role.RoleType> roles = new HashSet<>();
        roles.add(Role.RoleType.valueOf(dto.getRole()));
        User user = adminService.createUserWithRole(dto, roles);
        return ResponseEntity.ok(UserDTO.from(user)); // ✅ returns clean DTO
    }

    // 2. GET ALL USERS — ✅ returns List<UserResponseDTO> with roles as plain strings
    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        List<UserDTO> users = adminService.getAllUsers()
                .stream()
                .map(UserDTO::from)
                .collect(Collectors.toList());
        return ResponseEntity.ok(users);
    }

    // 3. ACTIVATE USER
    @PutMapping("/users/{id}/activate")
    public ResponseEntity<?> activateUser(@PathVariable Long id) {
        adminService.setUserStatus(id, true);
        return ResponseEntity.ok(Map.of("message", "User activated"));
    }

    // 4. DEACTIVATE USER
    @PutMapping("/users/{id}/deactivate")
    public ResponseEntity<?> deactivateUser(@PathVariable Long id) {
        adminService.setUserStatus(id, false);
        return ResponseEntity.ok(Map.of("message", "User deactivated"));
    }

    // 5. DELETE USER
    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        adminService.deleteUser(id);
        return ResponseEntity.ok(Map.of("message", "User deleted"));
    }

    // ─────────────────────────────────────────────
    // TEAM MANAGEMENT
    // ─────────────────────────────────────────────

    // 6. GET ALL TEAMS
    @GetMapping("/teams")
    public ResponseEntity<?> getAllTeams() {
        return ResponseEntity.ok(adminService.getAllTeams());
    }

    // 7. CREATE TEAM
    @PostMapping("/teams")
    public ResponseEntity<?> createTeam(@RequestBody Map<String, Object> req) {
        String name = (String) req.get("name");
        String desc = (String) req.get("description");
        Long managerId = req.get("managerId") != null
                ? Long.valueOf(req.get("managerId").toString()) : null;
        return ResponseEntity.ok(adminService.createTeam(name, desc, managerId));
    }

    // 8. ASSIGN MANAGER TO TEAM
    @PutMapping("/teams/{teamId}/assign-manager/{managerId}")
    public ResponseEntity<?> assignManager(
            @PathVariable Long teamId,
            @PathVariable Long managerId) {
        adminService.assignManagerToTeam(teamId, managerId);
        return ResponseEntity.ok(Map.of("message", "Manager assigned to team"));
    }

    // ─────────────────────────────────────────────
    // DASHBOARD & REPORTS
    // ─────────────────────────────────────────────

    // 9. SYSTEM OVERVIEW
    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboard() {
        return ResponseEntity.ok(adminService.getSystemOverview());
    }

    // 10. ACTIVITY LOGS
    @GetMapping("/logs")
    public ResponseEntity<?> getLogs() {
        return ResponseEntity.ok(adminService.getAllActivities());
    }

    // 11. TEAM PERFORMANCE REPORT
    @GetMapping("/reports/team/{teamId}")
    public ResponseEntity<?> teamReport(@PathVariable Long teamId) {
        return ResponseEntity.ok(adminService.generateTeamPerformanceReport(teamId));
    }

    // 12. ALL TASKS
    @GetMapping("/tasks")
    public ResponseEntity<?> getAllTasks() {
        return ResponseEntity.ok(adminService.getAllTasks());
    }
}
 */
package com.taskmanagement.controller;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taskmanagement.dto.UserDTO;
import com.taskmanagement.model.ActivityLog;
import com.taskmanagement.model.Role;
import com.taskmanagement.model.Team;
import com.taskmanagement.model.User;
import com.taskmanagement.repository.ActivityLogRepository;
import com.taskmanagement.repository.TeamRepository;
import com.taskmanagement.repository.UserRepository;
import com.taskmanagement.service.AdminService;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*") // 🔥 allow frontend

public class AdminController {

    @Autowired
    private TeamRepository teamRepository;

    @Autowired
    private UserRepository userRepository;

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // ✅ CREATE USER
    @PostMapping("/users")
    public ResponseEntity<?> createUser(@RequestBody UserDTO dto) {

        Set<Role.RoleType> roles = new HashSet<>();
        roles.add(Role.RoleType.valueOf(dto.getRole())); // ROLE_USER

        User user = adminService.createUserWithRole(dto, roles);

        return ResponseEntity.ok(UserDTO.from(user));
    }

    // ✅ GET USERS
    @GetMapping("/users")
    public ResponseEntity<?> getUsers() {
        List<UserDTO> users = adminService.getAllUsers()
                .stream()
                .map(UserDTO::from)
                .collect(Collectors.toList());

        return ResponseEntity.ok(users);
    }

    // ✅ CREATE TEAM
    @PostMapping("/teams")
    public ResponseEntity<?> createTeam(@RequestBody Map<String, Object> req) {

        String name = (String) req.get("name");
        String description = (String) req.get("description");

        Long managerId = null;
        if (req.get("managerId") != null && !req.get("managerId").toString().isEmpty()) {
            managerId = Long.parseLong(req.get("managerId").toString());
        }

        Team team = adminService.createTeam(name, description, managerId);

        return ResponseEntity.ok(team);
    }

    // ✅ GET TEAMS
    @GetMapping("/teams")
    public ResponseEntity<?> getTeams() {
        return ResponseEntity.ok(adminService.getAllTeams());
    }

    // Assign managet to team
    @PutMapping("/teams/{teamId}/assign-manager/{managerId}")
    public ResponseEntity<?> assignManager(
            @PathVariable Long teamId,
            @PathVariable Long managerId) {

        Team updatedTeam = adminService.assignManager(teamId, managerId);

        return ResponseEntity.ok(updatedTeam);
    }

    // ✅ ACTIVATE USER
    @PutMapping("/users/{id}/activate")
    public ResponseEntity<?> activateUser(@PathVariable Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setActive(true);
        userRepository.save(user);

        return ResponseEntity.ok("User activated");
    }

// ✅ DEACTIVATE USER
    @PutMapping("/users/{id}/deactivate")
    public ResponseEntity<?> deactivateUser(@PathVariable Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setActive(false);
        userRepository.save(user);

        return ResponseEntity.ok("User deactivated");
    }


    //Logs(Report)
    @Autowired
private ActivityLogRepository logRepository;

private void log(String actor, String action, String type) {
    ActivityLog log = new ActivityLog();
    log.setActor(actor);
    log.setAction(action);
    log.setType(type);
    logRepository.save(log);
}






    // DELETE USER
    // @DeleteMapping("/users/{id}")
    // public ResponseEntity<?> deleteUser(@PathVariable Long id) {

    //     User user = userRepository.findById(id)
    //             .orElseThrow(() -> new RuntimeException("User not found"));

    //     userRepository.delete(user);  // actually deletes from DB

    //     return ResponseEntity.ok("User deleted successfully");
    // }
}
