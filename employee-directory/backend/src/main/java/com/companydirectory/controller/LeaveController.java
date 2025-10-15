package com.companydirectory.controller;

import com.companydirectory.model.Employee;
import com.companydirectory.model.LeaveRequest;
import com.companydirectory.repository.EmployeeRepository;
import com.companydirectory.repository.LeaveRequestRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee/leaves")
public class LeaveController {
    private final LeaveRequestRepository leaveRequestRepository;
    private final EmployeeRepository employeeRepository;

    public LeaveController(LeaveRequestRepository leaveRequestRepository, EmployeeRepository employeeRepository) {
        this.leaveRequestRepository = leaveRequestRepository;
        this.employeeRepository = employeeRepository;
    }

    @PostMapping
    public ResponseEntity<?> applyLeave(Authentication auth, @RequestBody LeaveRequest lr) {
        String username = auth.getName();
        Employee e = employeeRepository.findAll().stream().filter(emp -> emp.getUser()!=null && emp.getUser().getUsername().equals(username)).findFirst().orElseThrow();
        lr.setEmployee(e);
        lr.setStatus(LeaveRequest.Status.PENDING);
        leaveRequestRepository.save(lr);
        return ResponseEntity.ok(lr);
    }
}
 