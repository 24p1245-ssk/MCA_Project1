package com.taskmanagement.controller;

import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.repository.TeamRepository;
import com.taskmanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/reports")
@CrossOrigin
public class ReportController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TeamRepository teamRepository;

    @Autowired
    private TaskRepository taskRepository;

    // Project Progress Report
    @GetMapping("/project-progress")
    public Map<String, Object> getProjectProgress() {
        Map<String, Object> report = new HashMap<>();

        long totalTasks = taskRepository.count();
        long completedTasks = taskRepository.countByStatus("DONE");
        long inProgressTasks = taskRepository.countByStatus("IN_PROGRESS");
        long todoTasks = taskRepository.countByStatus("TODO");

        report.put("totalTasks", totalTasks);
        report.put("completedTasks", completedTasks);
        report.put("inProgressTasks", inProgressTasks);
        report.put("todoTasks", todoTasks);

        return report;
    }

    // Team Productivity Report
    @GetMapping("/team-productivity")
    public Map<String, Object> getTeamProductivity() {
        Map<String, Object> report = new HashMap<>();

        report.put("totalUsers", userRepository.count());
        report.put("totalTeams", teamRepository.count());
        report.put("totalTasks", taskRepository.count());
        report.put("completedTasks", taskRepository.countByStatus("DONE"));

        return report;
    }
}