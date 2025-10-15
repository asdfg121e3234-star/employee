package com.companydirectory.service;

import com.companydirectory.config.JwtUtils;
import com.companydirectory.dto.AuthResponse;
import com.companydirectory.exception.ResourceNotFoundException;
import com.companydirectory.model.Role;
import com.companydirectory.model.User;
import com.companydirectory.repository.RoleRepository;
import com.companydirectory.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    public AuthService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder, JwtUtils jwtUtils) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }

    public AuthResponse authenticate(String username, String password) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new RuntimeException("Invalid credentials");
        }
        String token = jwtUtils.generateToken(user.getUsername(), user.getRole().getName());
        return new AuthResponse(token, user.getRole().getName(), user.getUsername());
    }

    public User register(String username, String rawPassword, String email, String roleName) {
        if (userRepository.findByUsername(username).isPresent()) throw new RuntimeException("Username exists");
        Role role = roleRepository.findByName(roleName).orElseThrow(() -> new ResourceNotFoundException("Role not found"));
        User u = new User();
        u.setUsername(username);
        u.setPasswordHash(passwordEncoder.encode(rawPassword));
        u.setEmail(email);
        u.setRole(role);
        u.setEnabled(true);
        return userRepository.save(u);
    }
}
