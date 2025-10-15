package com.companydirectory.service;

import com.companydirectory.exception.ResourceNotFoundException;
import com.companydirectory.model.Employee;
import com.companydirectory.model.User;
import com.companydirectory.repository.EmployeeRepository;
import com.companydirectory.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;
    private final com.companydirectory.util.FileStorageService fileStorageService;

    public EmployeeService(EmployeeRepository employeeRepository, UserRepository userRepository, com.companydirectory.util.FileStorageService fileStorageService) {
        this.employeeRepository = employeeRepository;
        this.userRepository = userRepository;
        this.fileStorageService = fileStorageService;
    }

    public Employee getByUsername(String username) {
        User u = userRepository.findByUsername(username).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Optional<Employee> e = employeeRepository.findById(u.getId());
        // try by user id link
        return employeeRepository.findAll().stream().filter(emp -> emp.getUser() != null && emp.getUser().getUsername().equals(username)).findFirst().orElseThrow(() -> new ResourceNotFoundException("Employee profile not found"));
    }

    public Employee updateProfile(String username, Employee updated) {
        Employee existing = getByUsername(username);
        existing.setFirstName(updated.getFirstName());
        existing.setLastName(updated.getLastName());
        existing.setPhone(updated.getPhone());
        existing.setSkills(updated.getSkills());
        return employeeRepository.save(existing);
    }

    public String uploadPhoto(String username, MultipartFile file) throws IOException {
        Employee e = getByUsername(username);
        String filename = fileStorageService.storeFile(file, "photos");
        e.setPhotoPath(filename);
        employeeRepository.save(e);
        return filename;
    }
}
