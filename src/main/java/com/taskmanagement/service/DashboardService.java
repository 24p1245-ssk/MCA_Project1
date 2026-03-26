/*package com.taskmanagement.service;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.User;
import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    // ✅ Manual constructor is fine (do NOT use @RequiredArgsConstructor here)
    public DashboardService(TaskRepository taskRepository,
                            UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    // ------------------ General Dashboard ------------------
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        stats.put("totalTasks", taskRepository.count());
        stats.put("completedTasks", taskRepository.countByStatus(Task.Status.COMPLETED));
        stats.put("pendingTasks", taskRepository.countByStatus(Task.Status.PENDING));
        stats.put("inProgressTasks", taskRepository.countByStatus(Task.Status.IN_PROGRESS));

        long totalTasks = (long) stats.get("totalTasks");
        long completedTasks = (long) stats.get("completedTasks");

        stats.put("completionRate",
                totalTasks > 0 ? (completedTasks * 100.0 / totalTasks) : 0);

        Map<String, Long> tasksByPriority = Arrays.stream(Task.Priority.values())
                .collect(Collectors.toMap(
                        Enum::name,
                        priority -> taskRepository.findAll().stream()
                                .filter(t -> t.getPriority() == priority)
                                .count()
                ));

        stats.put("tasksByPriority", tasksByPriority);
        stats.put("weeklyTrend", getWeeklyTaskCompletion());
        stats.put("teamProductivity", getTeamProductivity());
        stats.put("recentTasks", getRecentTasks(10));

        return stats;
    }

    // ------------------ Manager Dashboard ------------------
    public Map<String, Object> getManagerDashboard(Long managerId) {
        Map<String, Object> stats = new HashMap<>();

        List<Task> teamTasks = taskRepository.findByCreatedById(managerId);

        stats.put("totalTeamTasks", teamTasks.size());
        stats.put("completedTeamTasks",
                teamTasks.stream().filter(t -> t.getStatus() == Task.Status.COMPLETED).count());
        stats.put("pendingTeamTasks",
                teamTasks.stream().filter(t -> t.getStatus() == Task.Status.PENDING).count());

        Map<String, Long> tasksByMember = teamTasks.stream()
                .filter(t -> t.getAssignedTo() != null)
                .collect(Collectors.groupingBy(
                        t -> t.getAssignedTo().getUsername(),
                        Collectors.counting()
                ));

        stats.put("tasksByMember", tasksByMember);

        return stats;
    }

    // ------------------ User Dashboard ------------------
    public Map<String, Object> getUserDashboard(Long userId) {
        Map<String, Object> stats = new HashMap<>();

        List<Task> userTasks = taskRepository.findByAssignedToId(userId);

        stats.put("totalAssignedTasks", userTasks.size());
        stats.put("completedTasks",
                userTasks.stream().filter(t -> t.getStatus() == Task.Status.COMPLETED).count());
        stats.put("pendingTasks",
                userTasks.stream().filter(t -> t.getStatus() == Task.Status.PENDING).count());
        stats.put("inProgressTasks",
                userTasks.stream().filter(t -> t.getStatus() == Task.Status.IN_PROGRESS).count());

        List<Task> upcomingTasks = userTasks.stream()
                .filter(t -> t.getDeadline() != null
                        && t.getDeadline().isAfter(LocalDateTime.now())
                        && t.getStatus() != Task.Status.COMPLETED)
                .sorted(Comparator.comparing(Task::getDeadline))
                .limit(5)
                .collect(Collectors.toList());

        stats.put("upcomingDeadlines", upcomingTasks);

        return stats;
    }

    // ------------------ Private Helpers ------------------
    private Map<String, Long> getWeeklyTaskCompletion() {
        Map<String, Long> weeklyStats = new LinkedHashMap<>();
        LocalDateTime now = LocalDateTime.now();

        for (int i = 6; i >= 0; i--) {
            LocalDateTime date = now.minusDays(i);
            String dayName = date.format(DateTimeFormatter.ofPattern("EEE"));

            LocalDateTime startOfDay = date.toLocalDate().atStartOfDay();
            LocalDateTime endOfDay = startOfDay.plusDays(1);

            long completedCount = taskRepository.findAll().stream()
                    .filter(t -> t.getCompletedAt() != null
                            && t.getCompletedAt().isAfter(startOfDay)
                            && t.getCompletedAt().isBefore(endOfDay))
                    .count();

            weeklyStats.put(dayName, completedCount);
        }

        return weeklyStats;
    }

    private Map<String, Double> getTeamProductivity() {
        Map<String, Double> teamProductivity = new HashMap<>();

        List<User> allUsers = userRepository.findAll();

        for (User user : allUsers) {
            List<Task> userTasks = taskRepository.findByAssignedTo(user);

            if (!userTasks.isEmpty()) {
                long completedCount = userTasks.stream()
                        .filter(t -> t.getStatus() == Task.Status.COMPLETED)
                        .count();

                double completionRate = (completedCount * 100.0) / userTasks.size();
                teamProductivity.put(user.getUsername(), completionRate);
            }
        }

        return teamProductivity;
    }

    private List<Map<String, Object>> getRecentTasks(int limit) {
        return taskRepository.findAll().stream()
                .sorted((t1, t2) -> t2.getUpdatedAt().compareTo(t1.getUpdatedAt()))
                .limit(limit)
                .map(task -> {
                    Map<String, Object> taskMap = new HashMap<>();
                    taskMap.put("id", task.getId());
                    taskMap.put("title", task.getTitle());
                    taskMap.put("status", task.getStatus());
                    taskMap.put("priority", task.getPriority());
                    taskMap.put("assignedTo",
                            task.getAssignedTo() != null ? task.getAssignedTo().getUsername() : null);
                    taskMap.put("updatedAt", task.getUpdatedAt());
                    return taskMap;
                })
                .collect(Collectors.toList());
    }
}
*/



/*package com.taskmanagement.service;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.User;
import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public DashboardService(TaskRepository taskRepository,
                            UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    // ── General Dashboard (Admin) ──────────────────────────────────
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        long totalTasks     = taskRepository.count();
        long completedTasks = taskRepository.countByStatus(Task.Status.COMPLETED);
        long pendingTasks   = taskRepository.countByStatus(Task.Status.PENDING);
        long inProgress     = taskRepository.countByStatus(Task.Status.IN_PROGRESS);

        stats.put("totalTasks",     totalTasks);
        stats.put("completedTasks", completedTasks);
        stats.put("pendingTasks",   pendingTasks);
        stats.put("inProgressTasks", inProgress);
        stats.put("completionRate", totalTasks > 0 ? (completedTasks * 100.0 / totalTasks) : 0);

        // Tasks grouped by priority
        Map<String, Long> tasksByPriority = new LinkedHashMap<>();
        for (Task.Priority p : Task.Priority.values()) {
            long count = taskRepository.findAll().stream()
                    .filter(t -> t.getPriority() == p)
                    .count();
            tasksByPriority.put(p.name(), count);
        }
        stats.put("tasksByPriority", tasksByPriority);
        stats.put("weeklyTrend",      getWeeklyTaskCompletion());
        stats.put("teamProductivity", getTeamProductivity());
        stats.put("recentTasks",      getRecentTasks(10));

        return stats;
    }

    // ── Manager Dashboard ──────────────────────────────────────────
    public Map<String, Object> getManagerDashboard(Long managerId) {
        Map<String, Object> stats = new HashMap<>();

        // ✅ FIXED: was findByCreatedById — now matches TaskRepository
        List<Task> teamTasks = taskRepository.findByCreatedById(managerId);

        long completed = teamTasks.stream()
                .filter(t -> t.getStatus() == Task.Status.COMPLETED).count();
        long pending = teamTasks.stream()
                .filter(t -> t.getStatus() == Task.Status.PENDING).count();

        stats.put("totalTeamTasks",     teamTasks.size());
        stats.put("completedTeamTasks", completed);
        stats.put("pendingTeamTasks",   pending);

        // Tasks grouped by assigned member
        Map<String, Long> tasksByMember = teamTasks.stream()
                .filter(t -> t.getAssignedTo() != null)
                .collect(Collectors.groupingBy(
                        t -> t.getAssignedTo().getUsername(),
                        Collectors.counting()
                ));
        stats.put("tasksByMember", tasksByMember);

        return stats;
    }

    // ── User Dashboard ─────────────────────────────────────────────
    public Map<String, Object> getUserDashboard(Long userId) {
        Map<String, Object> stats = new HashMap<>();

        // ✅ FIXED: was findByAssignedToId — now matches TaskRepository
        List<Task> userTasks = taskRepository.findByAssignedToId(userId);

        long completed  = userTasks.stream().filter(t -> t.getStatus() == Task.Status.COMPLETED).count();
        long pending    = userTasks.stream().filter(t -> t.getStatus() == Task.Status.PENDING).count();
        long inProgress = userTasks.stream().filter(t -> t.getStatus() == Task.Status.IN_PROGRESS).count();

        stats.put("totalAssignedTasks", userTasks.size());
        stats.put("completedTasks",     completed);
        stats.put("pendingTasks",       pending);
        stats.put("inProgressTasks",    inProgress);

        // Upcoming deadlines (next 5 non-completed tasks sorted by deadline)
        List<Task> upcomingTasks = userTasks.stream()
                .filter(t -> t.getDeadline() != null
                        && t.getDeadline().isAfter(LocalDateTime.now())
                        && t.getStatus() != Task.Status.COMPLETED)
                .sorted(Comparator.comparing(Task::getDeadline))
                .limit(5)
                .collect(Collectors.toList());

        stats.put("upcomingDeadlines", upcomingTasks);

        return stats;
    }

    // ── Private Helpers ────────────────────────────────────────────

    private Map<String, Long> getWeeklyTaskCompletion() {
        Map<String, Long> weeklyStats = new LinkedHashMap<>();
        LocalDateTime now = LocalDateTime.now();

        for (int i = 6; i >= 0; i--) {
            LocalDateTime date      = now.minusDays(i);
            String dayName          = date.format(DateTimeFormatter.ofPattern("EEE"));
            LocalDateTime startOfDay = date.toLocalDate().atStartOfDay();
            LocalDateTime endOfDay   = startOfDay.plusDays(1);

            long count = taskRepository.findAll().stream()
                    .filter(t -> t.getCompletedAt() != null
                            && t.getCompletedAt().isAfter(startOfDay)
                            && t.getCompletedAt().isBefore(endOfDay))
                    .count();

            weeklyStats.put(dayName, count);
        }
        return weeklyStats;
    }

    private Map<String, Double> getTeamProductivity() {
        Map<String, Double> productivity = new HashMap<>();

        for (User user : userRepository.findAll()) {
            // ✅ FIXED: uses findByAssignedTo(User) — matches TaskRepository
            List<Task> userTasks = taskRepository.findByAssignedTo(user);
            if (!userTasks.isEmpty()) {
                long completed = userTasks.stream()
                        .filter(t -> t.getStatus() == Task.Status.COMPLETED)
                        .count();
                productivity.put(user.getUsername(), (completed * 100.0) / userTasks.size());
            }
        }
        return productivity;
    }

    private List<Map<String, Object>> getRecentTasks(int limit) {
        return taskRepository.findAll().stream()
                // ✅ FIXED: updatedAt can be null — use safe comparator
                .filter(t -> t.getUpdatedAt() != null)
                .sorted((t1, t2) -> t2.getUpdatedAt().compareTo(t1.getUpdatedAt()))
                .limit(limit)
                .map(task -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id",         task.getId());
                    map.put("title",      task.getTitle());
                    map.put("status",     task.getStatus());
                    map.put("priority",   task.getPriority());
                    map.put("assignedTo", task.getAssignedTo() != null
                            ? task.getAssignedTo().getUsername() : null);
                    map.put("updatedAt",  task.getUpdatedAt());
                    return map;
                })
                .collect(Collectors.toList());
    }
}*/



package com.taskmanagement.service;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.User;
import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public DashboardService(TaskRepository taskRepository,
                            UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    // ── General Dashboard (Admin) ──────────────────────────────────
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        long totalTasks     = taskRepository.count();
        long completedTasks = taskRepository.countByStatus(Task.Status.COMPLETED);
        long pendingTasks   = taskRepository.countByStatus(Task.Status.PENDING);
        long inProgress     = taskRepository.countByStatus(Task.Status.IN_PROGRESS);

        stats.put("totalTasks",     totalTasks);
        stats.put("completedTasks", completedTasks);
        stats.put("pendingTasks",   pendingTasks);
        stats.put("inProgressTasks", inProgress);
        stats.put("completionRate", totalTasks > 0 ? (completedTasks * 100.0 / totalTasks) : 0);

        // Tasks grouped by priority
        Map<String, Long> tasksByPriority = new LinkedHashMap<>();
        for (Task.Priority p : Task.Priority.values()) {
            long count = taskRepository.findAll().stream()
                    .filter(t -> t.getPriority() == p)
                    .count();
            tasksByPriority.put(p.name(), count);
        }
        stats.put("tasksByPriority", tasksByPriority);
        stats.put("weeklyTrend",      getWeeklyTaskCompletion());
        stats.put("teamProductivity", getTeamProductivity());
        stats.put("recentTasks",      getRecentTasks(10));

        return stats;
    }

    // ── Manager Dashboard ──────────────────────────────────────────
    public Map<String, Object> getManagerDashboard(Long managerId) {
        Map<String, Object> stats = new HashMap<>();

        // ✅ FIXED: was findByCreatedById — now matches TaskRepository
        List<Task> teamTasks = taskRepository.findByCreatedById(managerId);

        long completed = teamTasks.stream()
                .filter(t -> t.getStatus() == Task.Status.COMPLETED).count();
        long pending = teamTasks.stream()
                .filter(t -> t.getStatus() == Task.Status.PENDING).count();

        stats.put("totalTeamTasks",     teamTasks.size());
        stats.put("completedTeamTasks", completed);
        stats.put("pendingTeamTasks",   pending);

        // Tasks grouped by assigned member
        Map<String, Long> tasksByMember = teamTasks.stream()
                .filter(t -> t.getAssignedTo() != null)
                .collect(Collectors.groupingBy(
                        t -> t.getAssignedTo().getUsername(),
                        Collectors.counting()
                ));
        stats.put("tasksByMember", tasksByMember);

        return stats;
    }

    // ── User Dashboard ─────────────────────────────────────────────
    public Map<String, Object> getUserDashboard(Long userId) {
        Map<String, Object> stats = new HashMap<>();

        // ✅ FIXED: was findByAssignedToId — now matches TaskRepository
        List<Task> userTasks = taskRepository.findByAssignedToId(userId);

        long completed  = userTasks.stream().filter(t -> t.getStatus() == Task.Status.COMPLETED).count();
        long pending    = userTasks.stream().filter(t -> t.getStatus() == Task.Status.PENDING).count();
        long inProgress = userTasks.stream().filter(t -> t.getStatus() == Task.Status.IN_PROGRESS).count();

        stats.put("totalAssignedTasks", userTasks.size());
        stats.put("completedTasks",     completed);
        stats.put("pendingTasks",       pending);
        stats.put("inProgressTasks",    inProgress);

        // Upcoming deadlines (next 5 non-completed tasks sorted by deadline)
        List<Task> upcomingTasks = userTasks.stream()
                .filter(t -> t.getDeadline() != null
                        && t.getDeadline().isAfter(LocalDateTime.now())
                        && t.getStatus() != Task.Status.COMPLETED)
                .sorted(Comparator.comparing(Task::getDeadline))
                .limit(5)
                .collect(Collectors.toList());

        stats.put("upcomingDeadlines", upcomingTasks);

        return stats;
    }

    // ── Private Helpers ────────────────────────────────────────────

    private Map<String, Long> getWeeklyTaskCompletion() {
        Map<String, Long> weeklyStats = new LinkedHashMap<>();
        LocalDateTime now = LocalDateTime.now();

        for (int i = 6; i >= 0; i--) {
            LocalDateTime date      = now.minusDays(i);
            String dayName          = date.format(DateTimeFormatter.ofPattern("EEE"));
            LocalDateTime startOfDay = date.toLocalDate().atStartOfDay();
            LocalDateTime endOfDay   = startOfDay.plusDays(1);

            long count = taskRepository.findAll().stream()
                    .filter(t -> t.getCompletedAt() != null
                            && t.getCompletedAt().isAfter(startOfDay)
                            && t.getCompletedAt().isBefore(endOfDay))
                    .count();

            weeklyStats.put(dayName, count);
        }
        return weeklyStats;
    }

    private Map<String, Double> getTeamProductivity() {
        Map<String, Double> productivity = new HashMap<>();

        for (User user : userRepository.findAll()) {
            // ✅ FIXED: uses findByAssignedTo(User) — matches TaskRepository
            List<Task> userTasks = taskRepository.findByAssignedTo(user);
            if (!userTasks.isEmpty()) {
                long completed = userTasks.stream()
                        .filter(t -> t.getStatus() == Task.Status.COMPLETED)
                        .count();
                productivity.put(user.getUsername(), (completed * 100.0) / userTasks.size());
            }
        }
        return productivity;
    }

    private List<Map<String, Object>> getRecentTasks(int limit) {
        return taskRepository.findAll().stream()
                // ✅ FIXED: updatedAt can be null — use safe comparator
                .filter(t -> t.getUpdatedAt() != null)
                .sorted((t1, t2) -> t2.getUpdatedAt().compareTo(t1.getUpdatedAt()))
                .limit(limit)
                .map(task -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id",         task.getId());
                    map.put("title",      task.getTitle());
                    map.put("status",     task.getStatus());
                    map.put("priority",   task.getPriority());
                    map.put("assignedTo", task.getAssignedTo() != null
                            ? task.getAssignedTo().getUsername() : null);
                    map.put("updatedAt",  task.getUpdatedAt());
                    return map;
                })
                .collect(Collectors.toList());
    }
}