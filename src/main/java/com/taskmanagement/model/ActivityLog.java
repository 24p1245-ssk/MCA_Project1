/*package com.taskmanagement.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "activity_logs")
public class ActivityLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String action;
    private String entityType;
    private String entityId;
    private String details;

    // ✅ IMPORTANT (used in repository)
    private Long userId;

    private LocalDateTime timestamp;

    // ✅ GETTERS & SETTERS

    public Long getId() { return id; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getEntityType() { return entityType; }
    public void setEntityType(String entityType) { this.entityType = entityType; }

    public String getEntityId() { return entityId; }
    public void setEntityId(String entityId) { this.entityId = entityId; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
*/


package com.taskmanagement.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "activity_logs")
public class ActivityLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String actor;      // username who performed the action
    private String action;     // human-readable description
    private String type;       // CREATE | UPDATE | COMPLETE | DANGER

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // ── Getters & Setters ──────────────────────────

    public Long getId()                    { return id; }
    public void setId(Long id)             { this.id = id; }

    public String getActor()               { return actor; }
    public void setActor(String actor)     { this.actor = actor; }

    public String getAction()              { return action; }
    public void setAction(String action)   { this.action = action; }

    public String getType()                { return type; }
    public void setType(String type)       { this.type = type; }

    public LocalDateTime getCreatedAt()                    { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt)      { this.createdAt = createdAt; }
}



/*package com.taskmanagement.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "activity_logs")
public class ActivityLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String actor;      // username who performed the action
    private String action;     // description
    private String type;       // CREATE | UPDATE | COMPLETE | DANGER

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // ✅ Automatically set timestamp when log is created
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    // ── Getters & Setters ──────────────────────────

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getActor() { return actor; }
    public void setActor(String actor) { this.actor = actor; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public LocalDateTime getCreatedAt() { return createdAt; }
}*/