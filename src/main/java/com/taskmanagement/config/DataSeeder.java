/*package com.taskmanagement.config;

import com.taskmanagement.model.Role;
import com.taskmanagement.model.User;
import com.taskmanagement.repository.RoleRepository;
import com.taskmanagement.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {

            // ✅ Create roles using RoleType (not RoleName)
            Role adminRole = roleRepository.findByName(Role.RoleType.ROLE_ADMIN)
                    .orElseGet(() -> {
                        Role r = new Role();
                        r.setName(Role.RoleType.ROLE_ADMIN);
                        return roleRepository.save(r);
                    });

            Role managerRole = roleRepository.findByName(Role.RoleType.ROLE_MANAGER)
                    .orElseGet(() -> {
                        Role r = new Role();
                        r.setName(Role.RoleType.ROLE_MANAGER);
                        return roleRepository.save(r);
                    });

            Role userRole = roleRepository.findByName(Role.RoleType.ROLE_USER)
                    .orElseGet(() -> {
                        Role r = new Role();
                        r.setName(Role.RoleType.ROLE_USER);
                        return roleRepository.save(r);
                    });

            // ✅ Create ADMIN user
            if (!userRepository.existsByUsername("admin")) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setEmail("admin@taskflow.com");
                admin.setFirstName("Admin");
                admin.setLastName("User");
                admin.setActive(true);
                admin.setRoles(Set.of(adminRole));
                userRepository.save(admin);
                System.out.println("✅ Admin created: admin / admin123");
            }

            // ✅ Create MANAGER user
            if (!userRepository.existsByUsername("manager")) {
                User manager = new User();
                manager.setUsername("manager");
                manager.setPassword(passwordEncoder.encode("manager123"));
                manager.setEmail("manager@taskflow.com");
                manager.setFirstName("Manager");
                manager.setLastName("User");
                manager.setActive(true);
                manager.setRoles(Set.of(managerRole));
                userRepository.save(manager);
                System.out.println("✅ Manager created: manager / manager123");
            }

            // ✅ Create regular USER
            if (!userRepository.existsByUsername("user")) {
                User user = new User();
                user.setUsername("user");
                user.setPassword(passwordEncoder.encode("user123"));
                user.setEmail("user@taskflow.com");
                user.setFirstName("Regular");
                user.setLastName("User");
                user.setActive(true);
                user.setRoles(Set.of(userRole));
                userRepository.save(user);
                System.out.println("✅ User created: user / user123");
            }

            System.out.println("✅ Database seeded successfully!");
        };
    }
}

*/


package com.taskmanagement.config;

import org.springframework.context.annotation.Configuration;

// ✅ Users already created in MySQL directly
// DataSeeder disabled to prevent duplicate key errors
@Configuration
public class DataSeeder {
    // Empty - users are pre-seeded in MySQL
}