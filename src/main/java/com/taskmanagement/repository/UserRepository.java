/*package com.taskmanagement.repository;

import com.taskmanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // ✅ REQUIRED FOR LOGIN (FIX YOUR ERROR)
    Optional<User> findByUsername(String username);

    // ✅ ALREADY EXISTING
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

    List<User> findByTeamId(Long teamId);

    List<User> findByActiveTrue();
}*/


/*package com.taskmanagement.repository;

import com.taskmanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional; // ✅ IMPORTANT

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

    List<User> findByTeamId(Long teamId);

    List<User> findByActiveTrue();

    // ✅ REQUIRED FOR SECURITY
    Optional<User> findByUsername(String username);
}
    */

/*9package com.taskmanagement.repository;

import com.taskmanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

    // ✅ FIXED — matches boolean field "active" in User.java
    long countByActive(boolean active);
}*/



package com.taskmanagement.repository;

import com.taskmanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

    // ── Count active/inactive users ────────────────────────────────
    long countByActive(boolean active);

    // ── Find users by team (derived from @ManyToOne Team team) ─────
    List<User> findByTeamId(Long teamId);
}