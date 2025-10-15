package com.companydirectory.controller;

import com.companydirectory.model.Attendance;
import com.companydirectory.model.Employee;
import com.companydirectory.repository.EmployeeRepository;
import com.companydirectory.service.AttendanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee/attendance")
public class AttendanceController {
    private final AttendanceService attendanceService;
    private final EmployeeRepository employeeRepository;

    public AttendanceController(AttendanceService attendanceService, EmployeeRepository employeeRepository) {
        this.attendanceService = attendanceService;
        this.employeeRepository = employeeRepository;
    }

    @PostMapping("/checkin")
    public ResponseEntity<?> checkIn(Authentication auth) {
        String username = auth.getName();
        Employee e = employeeRepository.findAll().stream().filter(emp -> emp.getUser()!=null && emp.getUser().getUsername().equals(username)).findFirst().orElseThrow();
        Attendance a = attendanceService.checkIn(e.getId());
        return ResponseEntity.ok(a);
    }

    @PostMapping("/checkout")
    public ResponseEntity<?> checkOut(Authentication auth) {
        String username = auth.getName();
        Employee e = employeeRepository.findAll().stream().filter(emp -> emp.getUser()!=null && emp.getUser().getUsername().equals(username)).findFirst().orElseThrow();
        Attendance a = attendanceService.checkOut(e.getId());
        return ResponseEntity.ok(a);
    }
}
