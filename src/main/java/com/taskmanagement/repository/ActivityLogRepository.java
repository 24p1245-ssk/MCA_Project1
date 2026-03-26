/*package com.taskmanagement.repository;

import com.taskmanagement.model.ActivityLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {

    // ✅ ADD THIS (VERY IMPORTANT)
    List<ActivityLog> findByUserId(Long userId);
}
*/


package com.taskmanagement.repository;

import com.taskmanagement.model.ActivityLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {
    List<ActivityLog> findAllByOrderByCreatedAtDesc();
}