/* 
package com.taskmanagement.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "teams")
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;          // ✅ REQUIRED
    private String description;   // ✅ REQUIRED

    @ManyToOne
    @JoinColumn(name = "manager_id")
    private User manager;

    @OneToMany(mappedBy = "team")
    private Set<User> members = new HashSet<>();

    // ✅ GETTERS & SETTERS

    public Long getId() {
        return id;
    }

    public String getName() {     // ✅ FIX
        return name;
    }

    public void setName(String name) {   // ✅ FIX
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {   // ✅ FIX
        this.description = description;
    }

    public User getManager() {
        return manager;
    }

    public void setManager(User manager) {   // ✅ FIX
        this.manager = manager;
    }

    public Set<User> getMembers() {
        return members;
    }

    public void setMembers(Set<User> members) {
        this.members = members;
    }
}
*/

/*package com.taskmanagement.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "teams")
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    @ManyToOne
    @JoinColumn(name = "manager_id")
    private User manager;

    
    


    // 🔥 FIX: prevent lazy + infinite loop
    @OneToMany(mappedBy = "team", fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<User> members = new HashSet<>();

    // ===== GETTERS & SETTERS =====

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public User getManager() { return manager; }
    public void setManager(User manager) { this.manager = manager; }

    

    public Set<User> getMembers() { return members; }
    public void setMembers(Set<User> members) { this.members = members; }
}*/


package com.taskmanagement.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "teams")
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    @ManyToOne
    @JoinColumn(name = "manager_id")
    private User manager;

    // ✅ ADD THIS FIELD
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // ✅ AUTO SET DATE WHEN TEAM CREATED
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    // 🔥 prevent lazy + infinite loop
    @OneToMany(mappedBy = "team", fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<User> members = new HashSet<>();

    // ===== GETTERS & SETTERS =====

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public User getManager() { return manager; }
    public void setManager(User manager) { this.manager = manager; }

    // ✅ ADD GETTER FOR createdAt (VERY IMPORTANT)
    public LocalDateTime getCreatedAt() { return createdAt; }

    public Set<User> getMembers() { return members; }
    public void setMembers(Set<User> members) { this.members = members; }
}