/*package com.taskmanagement.service;

import org.springframework.stereotype.Service;

@Service
public class AuditService {

    public void logActivity(String action, String entity, String entityId, String message) {
        System.out.println("AUDIT LOG -> " + action + " | " + entity + " | " + entityId + " | " + message);
    }
}*/


package com.taskmanagement.service;

import com.taskmanagement.model.ActivityLog;
import com.taskmanagement.repository.ActivityLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditService {

    private final ActivityLogRepository activityLogRepository;

    public AuditService(ActivityLogRepository activityLogRepository) {
        this.activityLogRepository = activityLogRepository;
    }

    /**
     * Log an activity to the database.
     *
     * @param action     e.g. "CREATE_TASK", "UPDATE_USER"
     * @param entityType e.g. "Task", "User"
     * @param entityId   the ID of the entity affected
     * @param details    human-readable description
     */
    public void logActivity(String action, String entityType, String entityId, String details) {
        ActivityLog log = new ActivityLog();
        log.setActor(entityType + "#" + entityId);
        log.setAction(details);
        log.setType(action);
        //log.setCreatedAt(LocalDateTime.now());
        activityLogRepository.save(log);
    }
}