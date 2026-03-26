/*package com.taskmanagement.controller;

import com.taskmanagement.dto.ApiResponse;
import com.taskmanagement.model.Task;
import com.taskmanagement.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // ✅ GET ALL TASKS
    @GetMapping
    public ResponseEntity<?> getAllTasks() {
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    // ✅ GET TASK BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.getTaskById(id));
    }

    // ✅ CREATE TASK
    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody Map<String, Object> body) {
        Task task = taskService.createTaskFromMap(body);
        return ResponseEntity.ok(task);
    }

    // ✅ UPDATE TASK
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTask(@PathVariable Long id,
                                        @RequestBody Map<String, Object> body) {
        Task task = taskService.updateTaskFromMap(id, body);
        return ResponseEntity.ok(task);
    }

    // ✅ DELETE TASK
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.ok(new ApiResponse(true, "Task deleted"));
    }

    // ✅ UPDATE STATUS
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id,
                                          @RequestBody Map<String, String> body) {
        Task task = taskService.updateStatus(id, body.get("status"));
        return ResponseEntity.ok(task);
    }
}*/


package com.taskmanagement.controller;

import com.taskmanagement.dto.ApiResponse;
import com.taskmanagement.model.Task;
import com.taskmanagement.model.User;
import com.taskmanagement.repository.UserRepository;
import com.taskmanagement.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskService    taskService;
    private final UserRepository userRepository;

    public TaskController(TaskService taskService, UserRepository userRepository) {
        this.taskService    = taskService;
        this.userRepository = userRepository;
    }

    // ✅ GET TASKS — Admin/Manager sees all, User sees only their own
    @GetMapping
    public ResponseEntity<?> getAllTasks() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        boolean isAdminOrManager = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")
                            || a.getAuthority().equals("ROLE_MANAGER"));

        if (isAdminOrManager) {
            // Admin & Manager see all tasks
            return ResponseEntity.ok(taskService.getAllTasks());
        } else {
            // Regular user sees only tasks assigned to them
            User user = userRepository.findByUsername(username)
                    .orElse(null);
            if (user == null) return ResponseEntity.ok(List.of());
            return ResponseEntity.ok(taskService.getUserTasks(user.getId()));
        }
    }

    // ✅ GET TASK BY ID — User can only access their own task
    @GetMapping("/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable Long id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        boolean isAdminOrManager = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")
                            || a.getAuthority().equals("ROLE_MANAGER"));

        Task task = taskService.getTaskById(id);

        if (!isAdminOrManager) {
            // Check if this task belongs to the logged-in user
            if (task.getAssignedTo() == null ||
                !task.getAssignedTo().getUsername().equals(username)) {
                return ResponseEntity.status(403)
                        .body(new ApiResponse(false, "Access denied"));
            }
        }

        return ResponseEntity.ok(task);
    }

    // ✅ CREATE TASK — Admin/Manager only
    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody Map<String, Object> body) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        // Set createdBy from logged-in user
        String username = auth.getName();
        body.put("createdBy", username);

        Task task = taskService.createTaskFromMap(body);
        return ResponseEntity.ok(task);
    }

    // ✅ UPDATE TASK — Admin/Manager only
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTask(@PathVariable Long id,
                                        @RequestBody Map<String, Object> body) {
        Task task = taskService.updateTaskFromMap(id, body);
        return ResponseEntity.ok(task);
    }

    // ✅ DELETE TASK — Admin/Manager only
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.ok(new ApiResponse(true, "Task deleted"));
    }

    // ✅ UPDATE STATUS — User can update status of their own task
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id,
                                          @RequestBody Map<String, String> body) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        boolean isAdminOrManager = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")
                            || a.getAuthority().equals("ROLE_MANAGER"));

        Task task = taskService.getTaskById(id);

        if (!isAdminOrManager) {
            if (task.getAssignedTo() == null ||
                !task.getAssignedTo().getUsername().equals(username)) {
                return ResponseEntity.status(403)
                        .body(new ApiResponse(false, "Access denied"));
            }
        }

        Task updated = taskService.updateStatus(id, body.get("status"));
        return ResponseEntity.ok(updated);
    }
}