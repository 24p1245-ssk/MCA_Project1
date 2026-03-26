/*package com.taskmanagement.service;

import com.taskmanagement.dto.TaskDTO;
import com.taskmanagement.exception.ResourceNotFoundException;
import com.taskmanagement.model.Task;
import com.taskmanagement.model.Team;
import com.taskmanagement.model.User;
import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ManagerService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final TeamService teamService;
    private final UserService userService;
    private final AuditService auditService;

    public ManagerService(TaskRepository taskRepository,
                          UserRepository userRepository,
                          TeamService teamService,
                          UserService userService,
                          AuditService auditService) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.teamService = teamService;
        this.userService = userService;
        this.auditService = auditService;
    }

    // ✅ CREATE TASK
    @Transactional
    public Task createTask(TaskDTO taskDTO, Long managerId) {

        Task task = new Task();
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());

        // ✅ SAFE ENUM
        if (taskDTO.getPriority() != null) {
            task.setPriority(Task.Priority.valueOf(taskDTO.getPriority().toUpperCase()));
        }

        task.setDeadline(taskDTO.getDeadline());

        User manager = userService.getUserById(managerId);
        task.setCreatedBy(manager);

        // ✅ ASSIGN USER (optional)
        if (taskDTO.getAssignedToId() != null) {
            User assignedUser = userService.getUserById(taskDTO.getAssignedToId());
            task.setAssignedTo(assignedUser);
            task.setTeam(assignedUser.getTeam());
        }

        Task savedTask = taskRepository.save(task);

        auditService.logActivity(
                "CREATE_TASK",
                "Task",
                savedTask.getId().toString(),
                "Created task: " + savedTask.getTitle()
        );

        return savedTask;
    }

    // ✅ UPDATE TASK (FIX FOR YOUR ERROR)
    @Transactional
    public Task updateTask(Long taskId, TaskDTO taskDTO) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());

        if (taskDTO.getPriority() != null) {
            task.setPriority(Task.Priority.valueOf(taskDTO.getPriority().toUpperCase()));
        }

        if (taskDTO.getStatus() != null) {
            task.setStatus(Task.Status.valueOf(taskDTO.getStatus().toUpperCase()));

            if (task.getStatus() == Task.Status.COMPLETED) {
                task.setCompletedAt(LocalDateTime.now());
            }
        }

        task.setDeadline(taskDTO.getDeadline());

        Task updatedTask = taskRepository.save(task);

        auditService.logActivity(
                "UPDATE_TASK",
                "Task",
                taskId.toString(),
                "Updated task: " + task.getTitle()
        );

        return updatedTask;
    }

    // ✅ ASSIGN TASK
    @Transactional
    public Task assignTask(Long taskId, Long userId) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        User user = userService.getUserById(userId);

        task.setAssignedTo(user);
        task.setTeam(user.getTeam());

        return taskRepository.save(task);
    }

    // ✅ GET TEAM TASKS
    public List<Task> getTeamTasks(Long managerId) {
        User manager = userService.getUserById(managerId);

        if (manager.getTeam() == null) {
            return new ArrayList<>();
        }

        return taskRepository.findByTeamId(manager.getTeam().getId());
    }

    // ✅ FILTER TASKS
    public List<Task> filterTasks(Long managerId,
                                 String priority,
                                 String status,
                                 LocalDateTime deadline) {

        List<Task> tasks = getTeamTasks(managerId);

        return tasks.stream()
                .filter(t -> priority == null ||
                        t.getPriority().name().equalsIgnoreCase(priority))
                .filter(t -> status == null ||
                        t.getStatus().name().equalsIgnoreCase(status))
                .filter(t -> deadline == null ||
                        (t.getDeadline() != null &&
                                (t.getDeadline().isBefore(deadline)
                                        || t.getDeadline().isEqual(deadline))))
                .collect(Collectors.toList());
    }

    // ✅ TEAM PRODUCTIVITY
    public Map<String, Object> getTeamProductivity(Long managerId) {

        User manager = userService.getUserById(managerId);
        Team team = manager.getTeam();

        Map<String, Object> data = new HashMap<>();

        if (team == null) {
            return data;
        }

        List<Task> tasks = taskRepository.findByTeamId(team.getId());

        long completed = tasks.stream()
                .filter(t -> t.getStatus() == Task.Status.COMPLETED)
                .count();

        data.put("teamName", team.getName());
        data.put("totalTasks", tasks.size());
        data.put("completedTasks", completed);

        return data;
    }
}*/



package com.taskmanagement.service;

import com.taskmanagement.dto.TaskDTO;
import com.taskmanagement.exception.ResourceNotFoundException;
import com.taskmanagement.model.Task;
import com.taskmanagement.model.Team;
import com.taskmanagement.model.User;
import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ManagerService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final UserService    userService;
    private final AuditService   auditService;

    // ✅ FIXED: removed TeamService dependency (not needed — team comes from User.getTeam())
    public ManagerService(TaskRepository taskRepository,
                          UserRepository userRepository,
                          UserService userService,
                          AuditService auditService) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.userService    = userService;
        this.auditService   = auditService;
    }

    // ── CREATE TASK ────────────────────────────────────────────────
    @Transactional
    public Task createTask(TaskDTO taskDTO, Long managerId) {
        Task task = new Task();
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());

        if (taskDTO.getPriority() != null) {
            task.setPriority(Task.Priority.valueOf(taskDTO.getPriority().toUpperCase()));
        }

        task.setDeadline(taskDTO.getDeadline());

        User manager = userService.getUserById(managerId);
        task.setCreatedBy(manager);

        if (taskDTO.getAssignedToId() != null) {
            User assignedUser = userService.getUserById(taskDTO.getAssignedToId());
            task.setAssignedTo(assignedUser);
            task.setTeam(assignedUser.getTeam());  // team comes from the assigned user
        }

        task.setUpdatedAt(LocalDateTime.now());

        Task saved = taskRepository.save(task);
        auditService.logActivity("CREATE_TASK", "Task",
                saved.getId().toString(), "Created task: " + saved.getTitle());
        return saved;
    }

    // ── UPDATE TASK ────────────────────────────────────────────────
    @Transactional
    public Task updateTask(Long taskId, TaskDTO taskDTO) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found: " + taskId));

        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());

        if (taskDTO.getPriority() != null) {
            task.setPriority(Task.Priority.valueOf(taskDTO.getPriority().toUpperCase()));
        }

        if (taskDTO.getStatus() != null) {
            Task.Status newStatus = Task.Status.valueOf(taskDTO.getStatus().toUpperCase());
            task.setStatus(newStatus);
            if (newStatus == Task.Status.COMPLETED) {
                task.setCompletedAt(LocalDateTime.now());
            }
        }

        task.setDeadline(taskDTO.getDeadline());
        task.setUpdatedAt(LocalDateTime.now());

        Task updated = taskRepository.save(task);
        auditService.logActivity("UPDATE_TASK", "Task",
                taskId.toString(), "Updated task: " + task.getTitle());
        return updated;
    }

    // ── ASSIGN TASK TO USER ────────────────────────────────────────
    @Transactional
    public Task assignTask(Long taskId, Long userId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found: " + taskId));

        User user = userService.getUserById(userId);
        task.setAssignedTo(user);
        task.setTeam(user.getTeam());
        task.setUpdatedAt(LocalDateTime.now());

        return taskRepository.save(task);
    }

    // ── DELETE TASK ────────────────────────────────────────────────
    @Transactional
    public void deleteTask(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found: " + taskId));
        taskRepository.delete(task);
        auditService.logActivity("DELETE_TASK", "Task",
                taskId.toString(), "Deleted task: " + task.getTitle());
    }

    // ── GET TEAM TASKS ─────────────────────────────────────────────
    public List<Task> getTeamTasks(Long managerId) {
        User manager = userService.getUserById(managerId);
        Team team = manager.getTeam();

        if (team == null) return new ArrayList<>();

        // ✅ FIXED: uses findByTeam(Team) — Task has @ManyToOne Team, not teamId
        return taskRepository.findByTeam(team);
    }

    // ── FILTER TASKS ───────────────────────────────────────────────
    public List<Task> filterTasks(Long managerId,
                                  String priority,
                                  String status,
                                  LocalDateTime deadline) {
        return getTeamTasks(managerId).stream()
                .filter(t -> priority == null || (t.getPriority() != null
                        && t.getPriority().name().equalsIgnoreCase(priority)))
                .filter(t -> status == null || (t.getStatus() != null
                        && t.getStatus().name().equalsIgnoreCase(status)))
                .filter(t -> deadline == null || (t.getDeadline() != null
                        && !t.getDeadline().isAfter(deadline)))
                .collect(Collectors.toList());
    }

    // ── TEAM PRODUCTIVITY ──────────────────────────────────────────
    public Map<String, Object> getTeamProductivity(Long managerId) {
        User manager = userService.getUserById(managerId);
        Team team    = manager.getTeam();

        Map<String, Object> data = new HashMap<>();
        if (team == null) return data;

        // ✅ FIXED: uses findByTeam(Team)
        List<Task> tasks = taskRepository.findByTeam(team);
        long completed   = tasks.stream()
                .filter(t -> t.getStatus() == Task.Status.COMPLETED)
                .count();

        data.put("teamName",      team.getName());
        data.put("totalTasks",    tasks.size());
        data.put("completedTasks", completed);
        data.put("completionRate", tasks.size() > 0
                ? String.format("%.1f%%", (completed * 100.0) / tasks.size()) : "0%");

        return data;
    }
}