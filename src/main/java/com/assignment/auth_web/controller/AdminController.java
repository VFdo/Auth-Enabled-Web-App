package com.assignment.auth_web.controller;

import com.assignment.auth_web.model.Role;
import com.assignment.auth_web.model.User;
import com.assignment.auth_web.model.UserStatus;
import com.assignment.auth_web.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/users")
    public String manageUsers(Model model) {
        model.addAttribute("pendingUsers", userRepository.findByStatus(UserStatus.PENDING));
        model.addAttribute("approvedUsers", userRepository.findByStatus(UserStatus.APPROVED));
        return "admin/users";
    }

    @PostMapping("/users/{id}/approve")
    public String approveUser(@PathVariable Long id, @RequestParam String role) {
        User user = userRepository.findById(id).orElseThrow();
        user.setStatus(UserStatus.APPROVED);
        user.setRole(Role.valueOf(role.toUpperCase()));
        userRepository.save(user);
        return "redirect:/admin/users";
    }
}
