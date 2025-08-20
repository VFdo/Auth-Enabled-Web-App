package com.assignment.auth_web.controller;

import com.assignment.auth_web.model.CustomOAuth2User;
import com.assignment.auth_web.model.Role;
import com.assignment.auth_web.model.User;
import com.assignment.auth_web.model.UserStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.assignment.auth_web.repository.UserRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        String name = null;
        boolean isAdmin = false;

        if (auth.getPrincipal() instanceof OAuth2User) {
            // OAuth2 login (Google)
            OAuth2User oauth2User = (OAuth2User) auth.getPrincipal();
            String email = oauth2User.getAttribute("email");
            name = oauth2User.getAttribute("name");

            // Check our database for this user
            User user = userRepository.findByEmail(email).orElse(null);
            if (user == null || user.getStatus() != UserStatus.APPROVED) {
                return "redirect:/access-denied";
            }

        } else if (auth.getPrincipal() instanceof UserDetails) {
            // Username/password login
            UserDetails userDetails = (UserDetails) auth.getPrincipal();
            String username = userDetails.getUsername();

            User user = userRepository.findByUsername(username).orElse(null);
            if (user == null || user.getStatus() != UserStatus.APPROVED) {
                return "redirect:/access-denied";
            }

            name = user.getName();
            isAdmin = (user.getRole() == Role.ADMIN);
        }

        model.addAttribute("name", name);
        model.addAttribute("isAdmin", isAdmin);
        return "dashboard";
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }
}
