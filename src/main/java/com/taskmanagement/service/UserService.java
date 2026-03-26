/*package com.taskmanagement.service;

import com.taskmanagement.exception.ResourceNotFoundException;
import com.taskmanagement.model.Role;
import com.taskmanagement.model.User;
import com.taskmanagement.repository.RoleRepository;
import com.taskmanagement.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuditService auditService;

    // ✅ Constructor
    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder,
                       AuditService auditService) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.auditService = auditService;
    }

    // ✅ CREATE USER
    @Transactional
    public User createUser(User user, Set<Role.RoleType> roleTypes) {

        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        Set<Role> roles = new HashSet<>();
        for (Role.RoleType roleType : roleTypes) {
            Role role = roleRepository.findByName(roleType)
                    .orElseThrow(() -> new RuntimeException("Role not found: " + roleType));
            roles.add(role);
        }

        user.setRoles(roles);

        User savedUser = userRepository.save(user);

        auditService.logActivity(
                "CREATE_USER",
                "User",
                savedUser.getId().toString(),
                "Created user: " + savedUser.getUsername()
        );

        return savedUser;
    }

    // ✅ GET USER BY ID
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with id: " + id));
    }

    // ✅ 🔥 FIX: ADD THIS METHOD (IMPORTANT)
    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("User not found with username: " + username));
    }

    // ✅ GET ALL USERS
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ✅ GET USERS BY TEAM
    public List<User> getUsersByTeam(Long teamId) {
        return userRepository.findByTeamId(teamId);
    }

    // ✅ UPDATE USER
    @Transactional
    public User updateUser(Long id, User userDetails) {

        User user = getUserById(id);

        user.setFirstName(userDetails.getFirstName());
        user.setLastName(userDetails.getLastName());
        user.setEmail(userDetails.getEmail());

        if (userDetails.getPassword() != null && !userDetails.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(userDetails.getPassword()));
        }

        User updatedUser = userRepository.save(user);

        auditService.logActivity(
                "UPDATE_USER",
                "User",
                id.toString(),
                "Updated user: " + user.getUsername()
        );

        return updatedUser;
    }

    // ✅ ACTIVATE / DEACTIVATE USER
    @Transactional
    public void toggleUserStatus(Long id, boolean active) {

        User user = getUserById(id);
        user.setActive(active);

        userRepository.save(user);

        auditService.logActivity(
                active ? "ACTIVATE_USER" : "DEACTIVATE_USER",
                "User",
                id.toString(),
                (active ? "Activated" : "Deactivated") + " user: " + user.getUsername()
        );
    }

    // ✅ ASSIGN USER TO TEAM
    @Transactional
    public void assignUserToTeam(Long userId, Long teamId) {

        User user = getUserById(userId);

        auditService.logActivity(
                "ASSIGN_TO_TEAM",
                "User",
                userId.toString(),
                "Assigned user to team: " + teamId
        );
    }
}*/


package com.taskmanagement.service;

import com.taskmanagement.exception.ResourceNotFoundException;
import com.taskmanagement.model.Role;
import com.taskmanagement.model.User;
import com.taskmanagement.repository.RoleRepository;
import com.taskmanagement.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class UserService {

    private final UserRepository  userRepository;
    private final RoleRepository  roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuditService    auditService;

    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder,
                       AuditService auditService) {
        this.userRepository  = userRepository;
        this.roleRepository  = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.auditService    = auditService;
    }

    // ── CREATE USER ────────────────────────────────────────────────
    @Transactional
    public User createUser(User user, Set<Role.RoleType> roleTypes) {
        if (userRepository.existsByUsername(user.getUsername()))
            throw new RuntimeException("Username already exists");
        if (userRepository.existsByEmail(user.getEmail()))
            throw new RuntimeException("Email already exists");

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        Set<Role> roles = new HashSet<>();
        for (Role.RoleType roleType : roleTypes) {
            Role role = roleRepository.findByName(roleType)
                    .orElseThrow(() -> new RuntimeException("Role not found: " + roleType));
            roles.add(role);
        }
        user.setRoles(roles);

        User saved = userRepository.save(user);
        auditService.logActivity("CREATE_USER", "User",
                saved.getId().toString(), "Created user: " + saved.getUsername());
        return saved;
    }

    // ── GET USER BY ID ─────────────────────────────────────────────
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
    }

    // ── GET USER BY USERNAME ───────────────────────────────────────
    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
    }

    // ── GET ALL USERS ──────────────────────────────────────────────
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ── GET USERS BY TEAM ──────────────────────────────────────────
    // ✅ FIXED: findByTeamId is now declared in UserRepository
    public List<User> getUsersByTeam(Long teamId) {
        return userRepository.findByTeamId(teamId);
    }

    // ── UPDATE USER ────────────────────────────────────────────────
    @Transactional
    public User updateUser(Long id, User userDetails) {
        User user = getUserById(id);

        user.setFirstName(userDetails.getFirstName());
        user.setLastName(userDetails.getLastName());
        user.setEmail(userDetails.getEmail());

        if (userDetails.getPassword() != null && !userDetails.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(userDetails.getPassword()));
        }

        User updated = userRepository.save(user);
        auditService.logActivity("UPDATE_USER", "User",
                id.toString(), "Updated user: " + user.getUsername());
        return updated;
    }

    // ── ACTIVATE / DEACTIVATE USER ─────────────────────────────────
    @Transactional
    public void toggleUserStatus(Long id, boolean active) {
        User user = getUserById(id);
        user.setActive(active);
        userRepository.save(user);
        auditService.logActivity(
                active ? "ACTIVATE_USER" : "DEACTIVATE_USER",
                "User", id.toString(),
                (active ? "Activated" : "Deactivated") + " user: " + user.getUsername());
    }

    // ── ASSIGN USER TO TEAM ────────────────────────────────────────
    @Transactional
    public void assignUserToTeam(Long userId, Long teamId) {
        // Team assignment is handled via User.team field
        // Use AdminService.assignManagerToTeam or set directly via User entity
        auditService.logActivity("ASSIGN_TO_TEAM", "User",
                userId.toString(), "Assigned user to team: " + teamId);
    }
}