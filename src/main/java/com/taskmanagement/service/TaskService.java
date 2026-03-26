/*package com.taskmanagement.service;

import com.taskmanagement.exception.ResourceNotFoundException;
import com.taskmanagement.model.Task;
import com.taskmanagement.model.User;
import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final AuditService auditService;

    public TaskService(TaskRepository taskRepository,
                       UserRepository userRepository,
                       AuditService auditService) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.auditService = auditService;
    }

    // ✅ GET ALL TASKS
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // ✅ GET TASK BY ID
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Task not found: " + id));
    }

    // ✅ GET TASKS BY USER
    public List<Task> getUserTasks(Long userId) {
        return taskRepository.findByAssignedToId(userId);
    }

    // ✅ GET OVERDUE TASKS
    public List<Task> getOverdueTasks() {
        return taskRepository.findByDeadlineBeforeAndStatusNot(
                LocalDateTime.now(), Task.Status.COMPLETED);
    }

    // ✅ CREATE TASK FROM MAP
    @Transactional
    public Task createTaskFromMap(Map<String, Object> body) {
        Task task = new Task();
        task.setTitle((String) body.get("title"));
        task.setDescription((String) body.get("description"));

        // Priority
        String priority = (String) body.get("priority");
        if (priority != null) {
            try {
                task.setPriority(Task.Priority.valueOf(priority.toUpperCase()));
            } catch (Exception e) {
                task.setPriority(Task.Priority.MEDIUM);
            }
        } else {
            task.setPriority(Task.Priority.MEDIUM);
        }

        // Status
        String status = (String) body.get("status");
        if (status != null) {
            try {
                task.setStatus(Task.Status.valueOf(
                    status.toUpperCase()
                          .replace("TODO", "PENDING")
                          .replace("DONE", "COMPLETED")
                ));
            } catch (Exception e) {
                task.setStatus(Task.Status.PENDING);
            }
        } else {
            task.setStatus(Task.Status.PENDING);
        }

        // Assigned user
        String assignedTo = (String) body.get("assignedTo");
        if (assignedTo != null && !assignedTo.isEmpty()) {
            userRepository.findByUsername(assignedTo)
                    .ifPresent(task::setAssignedTo);
        }

        Task saved = taskRepository.save(task);
        auditService.logActivity("CREATE_TASK", "Task",
                saved.getId().toString(), "Created task: " + saved.getTitle());
        return saved;
    }

    // ✅ UPDATE TASK FROM MAP
    @Transactional
    public Task updateTaskFromMap(Long id, Map<String, Object> body) {
        Task task = getTaskById(id);

        if (body.get("title") != null)
            task.setTitle((String) body.get("title"));
        if (body.get("description") != null)
            task.setDescription((String) body.get("description"));

        String priority = (String) body.get("priority");
        if (priority != null) {
            try {
                task.setPriority(Task.Priority.valueOf(priority.toUpperCase()));
            } catch (Exception ignored) {}
        }

        String status = (String) body.get("status");
        if (status != null) {
            try {
                Task.Status newStatus = Task.Status.valueOf(
                    status.toUpperCase()
                          .replace("TODO", "PENDING")
                          .replace("DONE", "COMPLETED")
                );
                task.setStatus(newStatus);
                if (newStatus == Task.Status.COMPLETED) {
                    task.setCompletedAt(LocalDateTime.now());
                }
            } catch (Exception ignored) {}
        }

        String assignedTo = (String) body.get("assignedTo");
        if (assignedTo != null && !assignedTo.isEmpty()) {
            userRepository.findByUsername(assignedTo)
                    .ifPresent(task::setAssignedTo);
        }

        task.setUpdatedAt(LocalDateTime.now());
        Task updated = taskRepository.save(task);
        auditService.logActivity("UPDATE_TASK", "Task",
                id.toString(), "Updated task: " + task.getTitle());
        return updated;
    }

    // ✅ UPDATE STATUS ONLY
    @Transactional
    public Task updateStatus(Long id, String status) {
        Task task = getTaskById(id);
        try {
            Task.Status newStatus = Task.Status.valueOf(
                status.toUpperCase()
                      .replace("TODO", "PENDING")
                      .replace("DONE", "COMPLETED")
            );
            task.setStatus(newStatus);
            if (newStatus == Task.Status.COMPLETED) {
                task.setCompletedAt(LocalDateTime.now());
            }
        } catch (Exception e) {
            throw new RuntimeException("Invalid status: " + status);
        }
        task.setUpdatedAt(LocalDateTime.now());
        return taskRepository.save(task);
    }

    // ✅ DELETE TASK
    @Transactional
    public void deleteTask(Long id) {
        Task task = getTaskById(id);
        taskRepository.delete(task);
        auditService.logActivity("DELETE_TASK", "Task",
                id.toString(), "Deleted task: " + task.getTitle());
    }
}*/



/*package com.taskmanagement.service;

import com.taskmanagement.exception.ResourceNotFoundException;
import com.taskmanagement.model.Task;
import com.taskmanagement.model.User;
import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final AuditService   auditService;

    public TaskService(TaskRepository taskRepository,
                       UserRepository userRepository,
                       AuditService auditService) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.auditService   = auditService;
    }

    // ── GET ALL TASKS ──────────────────────────────────────────────
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // ── GET TASK BY ID ─────────────────────────────────────────────
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found: " + id));
    }

    // ── GET TASKS ASSIGNED TO USER ─────────────────────────────────
    // ✅ FIXED: findByAssignedToId is now declared in TaskRepository
    public List<Task> getUserTasks(Long userId) {
        return taskRepository.findByAssignedToId(userId);
    }

    // ── GET OVERDUE TASKS ──────────────────────────────────────────
    // ✅ FIXED: findByDeadlineBeforeAndStatusNot is now declared in TaskRepository
    public List<Task> getOverdueTasks() {
        return taskRepository.findByDeadlineBeforeAndStatusNot(
                LocalDateTime.now(), Task.Status.COMPLETED);
    }

    // ── CREATE TASK FROM MAP ───────────────────────────────────────
    @Transactional
    public Task createTaskFromMap(Map<String, Object> body) {
        Task task = new Task();
        task.setTitle((String) body.get("title"));
        task.setDescription((String) body.get("description"));

        // Priority
        String priority = (String) body.get("priority");
        if (priority != null) {
            try {
                task.setPriority(Task.Priority.valueOf(priority.toUpperCase()));
            } catch (Exception e) {
                task.setPriority(Task.Priority.MEDIUM);
            }
        } else {
            task.setPriority(Task.Priority.MEDIUM);
        }

        // Status
        String status = (String) body.get("status");
        if (status != null) {
            try {
                task.setStatus(Task.Status.valueOf(
                        status.toUpperCase()
                              .replace("TODO", "PENDING")
                              .replace("DONE", "COMPLETED")));
            } catch (Exception e) {
                task.setStatus(Task.Status.PENDING);
            }
        } else {
            task.setStatus(Task.Status.PENDING);
        }

        // Assigned user (by username)
        String assignedToUsername = (String) body.get("assignedTo");
        if (assignedToUsername != null && !assignedToUsername.isEmpty()) {
            userRepository.findByUsername(assignedToUsername)
                    .ifPresent(task::setAssignedTo);
        }

        task.setUpdatedAt(LocalDateTime.now());

        Task saved = taskRepository.save(task);
        auditService.logActivity("CREATE_TASK", "Task",
                saved.getId().toString(), "Created task: " + saved.getTitle());
        return saved;
    }

    // ── UPDATE TASK FROM MAP ───────────────────────────────────────
    @Transactional
    public Task updateTaskFromMap(Long id, Map<String, Object> body) {
        Task task = getTaskById(id);

        if (body.get("title") != null)
            task.setTitle((String) body.get("title"));
        if (body.get("description") != null)
            task.setDescription((String) body.get("description"));

        String priority = (String) body.get("priority");
        if (priority != null) {
            try {
                task.setPriority(Task.Priority.valueOf(priority.toUpperCase()));
            } catch (Exception ignored) {}
        }

        String status = (String) body.get("status");
        if (status != null) {
            try {
                Task.Status newStatus = Task.Status.valueOf(
                        status.toUpperCase()
                              .replace("TODO", "PENDING")
                              .replace("DONE", "COMPLETED"));
                task.setStatus(newStatus);
                if (newStatus == Task.Status.COMPLETED) {
                    task.setCompletedAt(LocalDateTime.now());
                }
            } catch (Exception ignored) {}
        }

        String assignedToUsername = (String) body.get("assignedTo");
        if (assignedToUsername != null && !assignedToUsername.isEmpty()) {
            userRepository.findByUsername(assignedToUsername)
                    .ifPresent(task::setAssignedTo);
        }

        task.setUpdatedAt(LocalDateTime.now());
        Task updated = taskRepository.save(task);
        auditService.logActivity("UPDATE_TASK", "Task",
                id.toString(), "Updated task: " + task.getTitle());
        return updated;
    }

    // ── UPDATE STATUS ONLY ─────────────────────────────────────────
    @Transactional
    public Task updateStatus(Long id, String status) {
        Task task = getTaskById(id);
        try {
            Task.Status newStatus = Task.Status.valueOf(
                    status.toUpperCase()
                          .replace("TODO", "PENDING")
                          .replace("DONE", "COMPLETED"));
            task.setStatus(newStatus);
            if (newStatus == Task.Status.COMPLETED) {
                task.setCompletedAt(LocalDateTime.now());
            }
        } catch (Exception e) {
            throw new RuntimeException("Invalid status: " + status);
        }
        task.setUpdatedAt(LocalDateTime.now());
        return taskRepository.save(task);
    }

    // ── DELETE TASK ────────────────────────────────────────────────
    @Transactional
    public void deleteTask(Long id) {
        Task task = getTaskById(id);
        taskRepository.delete(task);
        auditService.logActivity("DELETE_TASK", "Task",
                id.toString(), "Deleted task: " + task.getTitle());
    }
}*/


package com.taskmanagement.service;

import com.taskmanagement.exception.ResourceNotFoundException;
import com.taskmanagement.model.Task;
import com.taskmanagement.model.User;
import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final AuditService   auditService;

    public TaskService(TaskRepository taskRepository,
                       UserRepository userRepository,
                       AuditService auditService) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.auditService   = auditService;
    }

    // ── GET ALL TASKS (Admin/Manager) ──────────────────────────────
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // ── GET TASK BY ID ─────────────────────────────────────────────
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found: " + id));
    }

    // ── GET TASKS ASSIGNED TO USER (Regular User) ──────────────────
    public List<Task> getUserTasks(Long userId) {
        return taskRepository.findByAssignedToId(userId);
    }

    // ── GET OVERDUE TASKS ──────────────────────────────────────────
    public List<Task> getOverdueTasks() {
        return taskRepository.findByDeadlineBeforeAndStatusNot(
                LocalDateTime.now(), Task.Status.COMPLETED);
    }

    // ── CREATE TASK FROM MAP ───────────────────────────────────────
    @Transactional
    public Task createTaskFromMap(Map<String, Object> body) {
        Task task = new Task();
        task.setTitle((String) body.get("title"));
        task.setDescription((String) body.get("description"));

        // Priority
        String priority = (String) body.get("priority");
        if (priority != null) {
            try {
                task.setPriority(Task.Priority.valueOf(priority.toUpperCase()));
            } catch (Exception e) {
                task.setPriority(Task.Priority.MEDIUM);
            }
        } else {
            task.setPriority(Task.Priority.MEDIUM);
        }

        // Status
        String status = (String) body.get("status");
        if (status != null) {
            try {
                task.setStatus(Task.Status.valueOf(
                        status.toUpperCase()
                              .replace("TODO", "PENDING")
                              .replace("DONE", "COMPLETED")));
            } catch (Exception e) {
                task.setStatus(Task.Status.PENDING);
            }
        } else {
            task.setStatus(Task.Status.PENDING);
        }

        // Assigned user (by username)
        String assignedToUsername = (String) body.get("assignedTo");
        if (assignedToUsername != null && !assignedToUsername.isEmpty()) {
            userRepository.findByUsername(assignedToUsername)
                    .ifPresent(task::setAssignedTo);
        }

        // ✅ CreatedBy — set from logged-in manager/admin
        String createdByUsername = (String) body.get("createdBy");
        if (createdByUsername != null && !createdByUsername.isEmpty()) {
            userRepository.findByUsername(createdByUsername)
                    .ifPresent(task::setCreatedBy);
        }

        task.setUpdatedAt(LocalDateTime.now());

        Task saved = taskRepository.save(task);
        auditService.logActivity("CREATE_TASK", "Task",
                saved.getId().toString(), "Created task: " + saved.getTitle());
        return saved;
    }

    // ── UPDATE TASK FROM MAP ───────────────────────────────────────
    @Transactional
    public Task updateTaskFromMap(Long id, Map<String, Object> body) {
        Task task = getTaskById(id);

        if (body.get("title") != null)
            task.setTitle((String) body.get("title"));
        if (body.get("description") != null)
            task.setDescription((String) body.get("description"));

        String priority = (String) body.get("priority");
        if (priority != null) {
            try {
                task.setPriority(Task.Priority.valueOf(priority.toUpperCase()));
            } catch (Exception ignored) {}
        }

        String status = (String) body.get("status");
        if (status != null) {
            try {
                Task.Status newStatus = Task.Status.valueOf(
                        status.toUpperCase()
                              .replace("TODO", "PENDING")
                              .replace("DONE", "COMPLETED"));
                task.setStatus(newStatus);
                if (newStatus == Task.Status.COMPLETED) {
                    task.setCompletedAt(LocalDateTime.now());
                }
            } catch (Exception ignored) {}
        }

        String assignedToUsername = (String) body.get("assignedTo");
        if (assignedToUsername != null && !assignedToUsername.isEmpty()) {
            userRepository.findByUsername(assignedToUsername)
                    .ifPresent(task::setAssignedTo);
        }

        task.setUpdatedAt(LocalDateTime.now());
        Task updated = taskRepository.save(task);
        auditService.logActivity("UPDATE_TASK", "Task",
                id.toString(), "Updated task: " + task.getTitle());
        return updated;
    }

    // ── UPDATE STATUS ONLY ─────────────────────────────────────────
    @Transactional
    public Task updateStatus(Long id, String status) {
        Task task = getTaskById(id);
        try {
            Task.Status newStatus = Task.Status.valueOf(
                    status.toUpperCase()
                          .replace("TODO", "PENDING")
                          .replace("DONE", "COMPLETED"));
            task.setStatus(newStatus);
            if (newStatus == Task.Status.COMPLETED) {
                task.setCompletedAt(LocalDateTime.now());
            }
        } catch (Exception e) {
            throw new RuntimeException("Invalid status: " + status);
        }
        task.setUpdatedAt(LocalDateTime.now());
        return taskRepository.save(task);
    }

    // ── DELETE TASK ────────────────────────────────────────────────
    @Transactional
    public void deleteTask(Long id) {
        Task task = getTaskById(id);
        taskRepository.delete(task);
        auditService.logActivity("DELETE_TASK", "Task",
                id.toString(), "Deleted task: " + task.getTitle());
    }
}