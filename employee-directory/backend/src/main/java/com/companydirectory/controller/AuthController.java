package com.companydirectory.controller;

import com.companydirectory.dto.AuthRequest;
import com.companydirectory.dto.AuthResponse;
import com.companydirectory.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody AuthRequest req) {
        AuthResponse resp = authService.authenticate(req.getUsername(), req.getPassword());
        return ResponseEntity.ok(resp);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestParam String username, @RequestParam String password, @RequestParam String email, @RequestParam String role) {
        authService.register(username, password, email, role);
        return ResponseEntity.ok().body("User created");
    }
}
