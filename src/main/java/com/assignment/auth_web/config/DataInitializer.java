package com.assignment.auth_web.config;

import com.assignment.auth_web.model.Role;
import com.assignment.auth_web.model.User;
import com.assignment.auth_web.model.UserStatus;
import com.assignment.auth_web.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostConstruct
    public void init() {
        System.out.println("=== CREATING DEFAULT ADMIN ===");

        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setEmail("admin@company.com");
            admin.setName("Admin");
            admin.setPasswordHash(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ADMIN);
            admin.setStatus(UserStatus.APPROVED);
            admin.setProvider("local");

            User saved = userRepository.save(admin);
            System.out.println("Admin created with ID: " + saved.getId());
            System.out.println("Admin username: " + saved.getUsername());
            System.out.println("Admin role: " + saved.getRole());
            System.out.println("Admin status: " + saved.getStatus());
        } else {
            System.out.println("Admin user already exists");
        }

        // Count all users
        long count = userRepository.count();
        System.out.println("Total users in database: " + count);
        System.out.println("=== END ADMIN CREATION ===");
    }
}