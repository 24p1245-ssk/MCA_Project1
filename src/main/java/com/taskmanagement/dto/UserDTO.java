/*package com.taskmanagement.dto;

public class UserDTO {

    private String username;
    private String email;
    private String password;
    private String firstName;
    private String lastName;

    // ✅ ADD THIS
    private String role;

    // GETTERS & SETTERS

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // ✅ NEW
    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}*/







/*package com.taskmanagement.dto;

import com.taskmanagement.model.User;

import java.util.List;
import java.util.stream.Collectors;  */

/**
 * DTO returned to frontend for User data.
 * Roles are returned as plain strings e.g. ["ROLE_MANAGER"]
 * so the frontend hasRole() check works correctly.
 */

/* 
public class UserDTO {

    private Long id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private boolean active;
    private List<String> roles; // ✅ plain strings, not Role objects

    // ── Static factory — convert User entity → DTO ──────────────
    public static UserDTO from(User user) {
        UserDTO dto = new UserDTO();
        dto.id        = user.getId();
        dto.username  = user.getUsername();
        dto.email     = user.getEmail();
        dto.firstName = user.getFirstName();
        dto.lastName  = user.getLastName();
        dto.active    = user.isActive();

        // ✅ Convert Set<Role> → List<String> e.g. ["ROLE_MANAGER"]
        dto.roles = user.getRoles().stream()
                .map(role -> role.getName().name()) // Role.RoleType enum → String
                .collect(Collectors.toList());

        return dto;
    }

    // ── Getters ───────────────────────────────────────────────────
    public Long getId()          { return id; }
    public String getUsername()  { return username; }
    public String getEmail()     { return email; }
    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }
    public boolean isActive()    { return active; }
    public List<String> getRoles() { return roles; }
}
*/


package com.taskmanagement.dto;

import com.taskmanagement.model.User;
import java.util.List;
import java.util.stream.Collectors;

public class UserDTO {

    private Long id;
    private String username;
    private String email;
    private String password;   // ✅ REQUIRED
    private String firstName;
    private String lastName;
    private boolean active;
    private String role;       // ✅ REQUIRED
    private List<String> roles;

    public static UserDTO from(User user) {
        UserDTO dto = new UserDTO();
        dto.id = user.getId();
        dto.username = user.getUsername();
        dto.email = user.getEmail();
        dto.firstName = user.getFirstName();
        dto.lastName = user.getLastName();
        dto.active = user.isActive();

        dto.roles = user.getRoles().stream()
                .map(role -> role.getName().name())
                .collect(Collectors.toList());

        return dto;
    }

    // GETTERS
    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public boolean isActive() { return active; }
    public String getRole() { return role; }
    public List<String> getRoles() { return roles; }
}