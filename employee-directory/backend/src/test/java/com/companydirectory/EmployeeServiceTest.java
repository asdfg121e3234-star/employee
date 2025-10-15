package com.companydirectory;

import com.companydirectory.model.Employee;
import com.companydirectory.model.User;
import com.companydirectory.repository.EmployeeRepository;
import com.companydirectory.repository.UserRepository;
import com.companydirectory.service.EmployeeService;
import com.companydirectory.util.FileStorageService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class EmployeeServiceTest {
    private EmployeeRepository employeeRepository;
    private UserRepository userRepository;
    private FileStorageService fileStorageService;
    private EmployeeService employeeService;

    @BeforeEach
    public void setup() {
        employeeRepository = Mockito.mock(EmployeeRepository.class);
        userRepository = Mockito.mock(UserRepository.class);
        fileStorageService = Mockito.mock(FileStorageService.class);
        employeeService = new EmployeeService(employeeRepository, userRepository, fileStorageService);
    }

    @Test
    public void testUpdateProfile() {
        Employee existing = new Employee();
        existing.setId(1L);
        existing.setFirstName("Old");
        existing.setLastName("Name");
        // setup user and link to employee so lookup by username succeeds
        User user = new User();
        user.setId(1L);
        user.setUsername("user");
        existing.setUser(user);
        when(userRepository.findByUsername("user")).thenReturn(java.util.Optional.of(user));
        when(employeeRepository.findAll()).thenReturn(java.util.List.of(existing));
        when(employeeRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        Employee updated = new Employee();
        updated.setFirstName("New");
        updated.setLastName("Name");

        Employee result = employeeService.updateProfile("user", updated);
        assertEquals("New", result.getFirstName());
    }
}
