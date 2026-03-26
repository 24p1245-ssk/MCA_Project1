/*package com.taskmanagement.repository;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // ✅ REQUIRED METHODS
    List<Task> findByAssignedToId(Long userId);

    List<Task> findByAssignedTo(User user);

    List<Task> findByCreatedById(Long userId);

    List<Task> findByTeamId(Long teamId);

    // ✅ THIS FIXES YOUR ERROR
    long countByStatus(Task.Status status);

    // ✅ FOR OVERDUE TASKS
    List<Task> findByDeadlineBeforeAndStatusNot(LocalDateTime time, Task.Status status);
}
    */



/*package com.taskmanagement.repository;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.Team;
import com.taskmanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    // ✅ FIXED — uses Team object (not teamId) matching Task.java's @ManyToOne Team field
    long countByTeam(Team team);
    long countByTeamAndStatus(Team team, Task.Status status);

    // Count by status only (for system overview)
    long countByStatus(Task.Status status);

    // Get tasks by team
    List<Task> findByTeam(Team team);

    // Get tasks assigned to a specific user
    List<Task> findByAssignedTo(User user);

    // Get tasks created by a specific user
    List<Task> findByCreatedBy(User user);
}*/



package com.taskmanagement.repository;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.Team;
import com.taskmanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    //System Report
    
    long countByStatus(String status);


    // ── By Status ──────────────────────────────────────────────────
    long countByStatus(Task.Status status);

    // ── By Team object (Task has @ManyToOne Team, not teamId) ──────
    long countByTeam(Team team);
    long countByTeamAndStatus(Team team, Task.Status status);
    List<Task> findByTeam(Team team);

    // ── By AssignedTo object ───────────────────────────────────────
    List<Task> findByAssignedTo(User user);

    // ── By AssignedTo ID (derived from @ManyToOne User assignedTo) ─
    List<Task> findByAssignedToId(Long userId);

    // ── By CreatedBy ID ────────────────────────────────────────────
    List<Task> findByCreatedById(Long managerId);

    // ── By Team ID (derived from @ManyToOne Team team) ─────────────
    List<Task> findByTeamId(Long teamId);

    // ── Overdue tasks ──────────────────────────────────────────────
    List<Task> findByDeadlineBeforeAndStatusNot(LocalDateTime deadline, Task.Status status);
}