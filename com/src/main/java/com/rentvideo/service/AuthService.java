package com.rentvideo.service;


import com.rentvideo.config.JwtUtils;
import com.rentvideo.model.User;
import com.rentvideo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    // 1. REGISTER USER
    public String register(User user) {
        // Check if user already exists
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered!");
        }

        // Hash the password before saving!
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Default role to CUSTOMER if not provided
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("ROLE_CUSTOMER");
        } else {
            // Ensure role has ROLE_ prefix for Spring Security
            user.setRole("ROLE_" + user.getRole().toUpperCase());
        }

        userRepository.save(user);
        return "User registered successfully!";
    }

    // 2. LOGIN USER & GENERATE TOKEN
    public String login(String email, String rawPassword) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        // Compare raw password with hashed password in DB
        if (passwordEncoder.matches(rawPassword, user.getPassword())) {
            // If match, generate the JWT key
            return jwtUtils.generateToken(user.getEmail());
        } else {
            throw new RuntimeException("Invalid credentials!");
        }
    }
}