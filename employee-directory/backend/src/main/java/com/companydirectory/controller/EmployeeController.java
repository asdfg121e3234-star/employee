package com.companydirectory.controller;

import com.companydirectory.model.Employee;
import com.companydirectory.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication auth) {
        String username = auth.getName();
        Employee e = employeeService.getByUsername(username);
        return ResponseEntity.ok(e);
    }

    @PutMapping("/me")
    public ResponseEntity<?> updateMe(Authentication auth, @RequestBody Employee updated) {
        String username = auth.getName();
        Employee e = employeeService.updateProfile(username, updated);
        return ResponseEntity.ok(e);
    }

    @PostMapping(value = "/me/photo")
    public ResponseEntity<?> uploadPhoto(Authentication auth, @RequestParam MultipartFile file) throws IOException {
        String username = auth.getName();
        String filename = employeeService.uploadPhoto(username, file);
        return ResponseEntity.ok().body(java.util.Map.of("filename", filename));
    }
}
