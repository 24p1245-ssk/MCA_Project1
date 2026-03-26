/* 
package com.taskmanagement.service;

import com.taskmanagement.dto.UserDTO;
import com.taskmanagement.model.*;
import com.taskmanagement.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.validation.Valid;

import java.util.*;

@Service
public class AdminService {

    private final UserService userService;
    private final TeamService teamService;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final ActivityLogRepository activityLogRepository;

    public AdminService(UserService userService,
                        TeamService teamService,
                        TaskRepository taskRepository,
                        UserRepository userRepository,
                        ActivityLogRepository activityLogRepository) {
        this.userService = userService;
        this.teamService = teamService;
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.activityLogRepository = activityLogRepository;
    }

    @Transactional
    public User createUserWithRole(UserDTO userDTO, Set<Role.RoleType> roles) {

        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setEmail(userDTO.getEmail());
        user.setPassword(userDTO.getPassword());
        user.setFirstName(userDTO.getFirstName());
        user.setLastName(userDTO.getLastName());

        return userService.createUser(user, roles);
    }

    @Transactional
    public Team createTeam(String name, String description, Long managerId) {

        Team team = new Team();
        team.setName(name);
        team.setDescription(description);

        if (managerId != null) {
            User manager = userService.getUserById(managerId);
            team.setManager(manager);
        }

        return teamService.createTeam(team);
    }

    @Transactional
    public void assignManagerToTeam(Long teamId, Long managerId) {
        teamService.assignManager(teamId, managerId);
    }

    // ✅ FIX ADDED HERE
    @Transactional
    public void toggleUserStatus(Long userId, boolean active) {

        User user = userService.getUserById(userId);

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        user.setActive(active);
        userRepository.save(user);
    }

    public Map<String, Object> getSystemOverview() {

        Map<String, Object> overview = new HashMap<>();

        overview.put("totalUsers", userRepository.count());
        overview.put("activeUsers", userRepository.findByActiveTrue().size());
        overview.put("totalTeams", teamService.getAllTeams().size());

        overview.put("totalTasks", taskRepository.count());

        return overview;
    }

    public List<ActivityLog> getUserActivities(Long userId) {

        if (userId != null) {
            return activityLogRepository.findAll(); // safe fallback
        }

        return activityLogRepository.findAll();
    }

    public Map<String, Object> generateTeamPerformanceReport(Long teamId) {

        Map<String, Object> report = new HashMap<>();

        List<Task> teamTasks = taskRepository.findByTeamId(teamId);
        Team team = teamService.getTeamById(teamId);

        report.put("teamName", team.getName());
        report.put("totalTasks", teamTasks.size());

        return report;
    }
}
*/



/* 
package com.taskmanagement.service;

import com.taskmanagement.dto.UserDTO;
import com.taskmanagement.model.*;
import com.taskmanagement.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class AdminService {

    private final UserService userService;
    private final TeamService teamService;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final ActivityLogRepository activityLogRepository;

    public AdminService(UserService userService,
                        TeamService teamService,
                        TaskRepository taskRepository,
                        UserRepository userRepository,
                        ActivityLogRepository activityLogRepository) {
        this.userService = userService;
        this.teamService = teamService;
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.activityLogRepository = activityLogRepository;
    }

    // ✅ CREATE USER WITH ROLE
    @Transactional
    public User createUserWithRole(UserDTO userDTO, Set<Role.RoleType> roles) {

        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setEmail(userDTO.getEmail());
        user.setPassword(userDTO.getPassword());
        user.setFirstName(userDTO.getFirstName());
        user.setLastName(userDTO.getLastName());
        user.setActive(true);

        // 🔥 delegate to UserService
        return userService.createUser(user, roles);
    }

    // ✅ CREATE TEAM
    @Transactional
    public Team createTeam(String name, String description, Long managerId) {

        Team team = new Team();
        team.setName(name);
        team.setDescription(description);

        if (managerId != null) {
            User manager = userService.getUserById(managerId);

            if (manager == null) {
                throw new RuntimeException("Manager not found");
            }

            team.setManager(manager);
            manager.setTeam(team); // 🔥 IMPORTANT RELATION
        }

        return teamService.createTeam(team);
    }

    // ✅ ASSIGN MANAGER TO TEAM
    @Transactional
    public void assignManagerToTeam(Long teamId, Long managerId) {

        Team team = teamService.getTeamById(teamId);
        User manager = userService.getUserById(managerId);

        if (team == null) {
            throw new RuntimeException("Team not found");
        }

        if (manager == null) {
            throw new RuntimeException("User not found");
        }

        team.setManager(manager);
        manager.setTeam(team);

        userRepository.save(manager);
    }

    // ✅ ACTIVATE / DEACTIVATE USER
    @Transactional
    public void toggleUserStatus(Long userId, boolean active) {

        User user = userService.getUserById(userId);

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        user.setActive(active);
        userRepository.save(user);
    }

    // ✅ SYSTEM OVERVIEW (DASHBOARD)
    public Map<String, Object> getSystemOverview() {

        Map<String, Object> overview = new HashMap<>();

        overview.put("totalUsers", userRepository.count());
        overview.put("activeUsers", userRepository.findByActiveTrue().size());
        overview.put("totalTeams", teamService.getAllTeams().size());
        overview.put("totalTasks", taskRepository.count());

        return overview;
    }

    // ✅ USER ACTIVITIES
    public List<ActivityLog> getUserActivities(Long userId) {

        if (userId != null) {
            // 🔥 if you have method → use it
            // return activityLogRepository.findByUserId(userId);
        }

        return activityLogRepository.findAll();
    }

    // ✅ TEAM PERFORMANCE REPORT
    public Map<String, Object> generateTeamPerformanceReport(Long teamId) {

        Map<String, Object> report = new HashMap<>();

        Team team = teamService.getTeamById(teamId);
        List<Task> tasks = taskRepository.findByTeamId(teamId);

        if (team == null) {
            throw new RuntimeException("Team not found");
        }

        long completed = tasks.stream()
                .filter(t -> t.getStatus() == Task.Status.COMPLETED)
                .count();

        report.put("teamName", team.getName());
        report.put("totalTasks", tasks.size());
        report.put("completedTasks", completed);

        return report;
    }
}
*/


/* 
package com.taskmanagement.service;

import com.taskmanagement.dto.UserDTO;
import com.taskmanagement.model.*;
import com.taskmanagement.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class AdminService {

    private final UserService userService;
    private final TeamService teamService;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final ActivityLogRepository activityLogRepository;

    public AdminService(UserService userService,
                        TeamService teamService,
                        TaskRepository taskRepository,
                        UserRepository userRepository,
                        ActivityLogRepository activityLogRepository) {
        this.userService = userService;
        this.teamService = teamService;
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.activityLogRepository = activityLogRepository;
    }

    // ✅ CREATE USER
    @Transactional
    public User createUserWithRole(UserDTO userDTO, Set<Role.RoleType> roles) {

        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setEmail(userDTO.getEmail());
        user.setPassword(userDTO.getPassword());
        user.setFirstName(userDTO.getFirstName());
        user.setLastName(userDTO.getLastName());
        user.setActive(true);

        return userService.createUser(user, roles);
    }

    // ✅ GET ALL USERS
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ✅ CREATE TEAM
    @Transactional
    public Team createTeam(String name, String description, Long managerId) {

        Team team = new Team();
        team.setName(name);
        team.setDescription(description);

        if (managerId != null) {
            User manager = userService.getUserById(managerId);

            if (manager == null) {
                throw new RuntimeException("Manager not found");
            }

            team.setManager(manager);
            manager.setTeam(team);
        }

        return teamService.createTeam(team);
    }

    // ✅ ASSIGN MANAGER
    @Transactional
    public void assignManagerToTeam(Long teamId, Long managerId) {

        Team team = teamService.getTeamById(teamId);
        User manager = userService.getUserById(managerId);

        if (team == null) throw new RuntimeException("Team not found");
        if (manager == null) throw new RuntimeException("User not found");

        team.setManager(manager);
        manager.setTeam(team);

        userRepository.save(manager);
    }

    // ✅ ACTIVATE / DEACTIVATE USER
    @Transactional
    public void toggleUserStatus(Long userId) {

        User user = userService.getUserById(userId);

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        user.setActive(!user.isActive());
        userRepository.save(user);
    }

    // ✅ SYSTEM OVERVIEW
    public Map<String, Object> getSystemOverview() {

        Map<String, Object> overview = new HashMap<>();

        long totalUsers = userRepository.count();
        long activeUsers = userRepository.findAll()
                .stream()
                .filter(User::isActive)
                .count();

        long totalTeams = teamService.getAllTeams().size();
        long totalTasks = taskRepository.count();

        overview.put("totalUsers", totalUsers);
        overview.put("activeUsers", activeUsers);
        overview.put("totalTeams", totalTeams);
        overview.put("totalTasks", totalTasks);

        return overview;
    }

    // ✅ ACTIVITY LOGS
    public List<ActivityLog> getAllActivities() {
        return activityLogRepository.findAll();
    }

    // ✅ TEAM PERFORMANCE REPORT
    public Map<String, Object> generateTeamPerformanceReport(Long teamId) {

        Team team = teamService.getTeamById(teamId);

        if (team == null) {
            throw new RuntimeException("Team not found");
        }

        List<Task> tasks = taskRepository.findByTeamId(teamId);

        long completedTasks = tasks.stream()
                .filter(t -> t.getStatus().name().equalsIgnoreCase("COMPLETED"))
                .count();

        Map<String, Object> report = new HashMap<>();
        report.put("teamName", team.getName());
        report.put("totalTasks", tasks.size());
        report.put("completedTasks", completedTasks);

        return report;
    }
}
*/

/*package com.taskmanagement.service;

import com.taskmanagement.dto.UserDTO;
import com.taskmanagement.model.*;
import com.taskmanagement.repository.*;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final TeamRepository teamRepository;
    private final TaskRepository taskRepository;
    private final ActivityLogRepository activityLogRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminService(UserRepository userRepository,
                        RoleRepository roleRepository,
                        TeamRepository teamRepository,
                        TaskRepository taskRepository,
                        ActivityLogRepository activityLogRepository,
                        PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.teamRepository = teamRepository;
        this.taskRepository = taskRepository;
        this.activityLogRepository = activityLogRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ✅ CREATE USER
    public User createUserWithRole(UserDTO dto, Set<Role.RoleType> roleTypes) {

        if (dto.getPassword() == null || dto.getRole() == null) {
            throw new RuntimeException("Password or Role missing");
        }

        if (userRepository.existsByUsername(dto.getUsername()))
            throw new RuntimeException("Username already exists");

        if (userRepository.existsByEmail(dto.getEmail()))
            throw new RuntimeException("Email already exists");

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setActive(true);

        Set<Role> roles = new HashSet<>();
        for (Role.RoleType type : roleTypes) {
            Role role = roleRepository.findByName(type)
                    .orElseThrow(() -> new RuntimeException("Role not found: " + type));
            roles.add(role);
        }

        user.setRoles(roles);

        return userRepository.save(user);
    }

    // ✅ GET USERS
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ✅ ACTIVATE / DEACTIVATE
    public void setUserStatus(Long id, boolean active) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setActive(active);
        userRepository.save(user);
    }

    // ✅ DELETE
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // ✅ TEAMS
    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    public Team createTeam(String name, String desc, Long managerId) {
        Team team = new Team();
        team.setName(name);
        team.setDescription(desc);

        if (managerId != null) {
            User manager = userRepository.findById(managerId)
                    .orElseThrow(() -> new RuntimeException("Manager not found"));
            team.setManager(manager);
        }

        return teamRepository.save(team);
    }

    // ✅ DASHBOARD
    public Map<String, Object> getSystemOverview() {
        Map<String, Object> map = new HashMap<>();
        map.put("users", userRepository.count());
        map.put("teams", teamRepository.count());
        map.put("tasks", taskRepository.count());
        return map;
    }

    public List<ActivityLog> getAllActivities() {
        return activityLogRepository.findAll();
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
}*/




package com.taskmanagement.service;

import com.taskmanagement.dto.UserDTO;
import com.taskmanagement.model.*;
import com.taskmanagement.repository.*;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final TeamRepository teamRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminService(UserRepository userRepository,
                        RoleRepository roleRepository,
                        TeamRepository teamRepository,
                        PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.teamRepository = teamRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ✅ CREATE USER
    public User createUserWithRole(UserDTO dto, Set<Role.RoleType> roleTypes) {

        if (userRepository.existsByUsername(dto.getUsername()))
            throw new RuntimeException("Username already exists");

        if (userRepository.existsByEmail(dto.getEmail()))
            throw new RuntimeException("Email already exists");

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setActive(true);

        Set<Role> roles = new HashSet<>();
        for (Role.RoleType type : roleTypes) {
            Role role = roleRepository.findByName(type)
                    .orElseThrow(() -> new RuntimeException("Role not found: " + type));
            roles.add(role);
        }

        user.setRoles(roles);

        return userRepository.save(user);
    }

    // ✅ GET USERS
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ✅ CREATE TEAM
    public Team createTeam(String name, String description, Long managerId) {

        if (name == null || name.isEmpty())
            throw new RuntimeException("Team name is required");

        Team team = new Team();
        team.setName(name);
        team.setDescription(description);

        if (managerId != null) {
            User manager = userRepository.findById(managerId)
                    .orElseThrow(() -> new RuntimeException("Manager not found"));
            team.setManager(manager);
        }

        return teamRepository.save(team);
    }

    // ✅ GET TEAMS
    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    // Asssingn team manager
    public Team assignManager(Long teamId, Long managerId) {
    Team team = teamRepository.findById(teamId)
            .orElseThrow(() -> new RuntimeException("Team not found"));

    User manager = userRepository.findById(managerId)
            .orElseThrow(() -> new RuntimeException("Manager not found"));

    team.setManager(manager);

    return teamRepository.save(team);
}
}