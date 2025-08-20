package com.assignment.auth_web.service;

import com.assignment.auth_web.model.User;
import com.assignment.auth_web.model.UserStatus;
import com.assignment.auth_web.repository.UserRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class OAuth2LoginSuccessHandler implements AuthenticationSuccessHandler {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {

        System.out.println("=== OAuth2 Login Success Handler ===");

        OAuth2User oauth2User = (OAuth2User) authentication.getPrincipal();
        String email = oauth2User.getAttribute("email");
        String name = oauth2User.getAttribute("name");
        String providerId = oauth2User.getAttribute("sub");

        System.out.println("Processing OAuth2 user: " + email);

        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) {
            System.out.println("Creating new OAuth2 user...");
            user = new User(email, name, "google");
            user.setProviderId(providerId);
            user.setStatus(UserStatus.PENDING);
            userRepository.save(user);
            System.out.println("New OAuth2 user created");
        }

        if (user.getStatus() != UserStatus.APPROVED) {
            response.sendRedirect("/access-denied");
            return;
        }

        response.sendRedirect("/dashboard");
    }
}
