package com.companydirectory.controller;

import com.companydirectory.model.Employee;
import com.companydirectory.model.Department;
import com.companydirectory.repository.DepartmentRepository;
import com.companydirectory.repository.EmployeeRepository;
// export endpoints moved to ExportController
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public AdminController(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    @GetMapping("/employees")
    public List<Employee> listEmployees() {
        return employeeRepository.findAll();
    }

    @PostMapping("/employees")
    public Employee createEmployee(@RequestBody Employee e) {
        return employeeRepository.save(e);
    }

    @PutMapping("/employees/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id, @RequestBody Employee e) {
        return employeeRepository.findById(id).map(existing -> {
            existing.setFirstName(e.getFirstName());
            existing.setLastName(e.getLastName());
            existing.setEmail(e.getEmail());
            existing.setPhone(e.getPhone());
            employeeRepository.save(existing);
            return ResponseEntity.ok(existing);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/employees/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
        employeeRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/departments")
    public List<Department> listDepartments() { return departmentRepository.findAll(); }

    @PostMapping("/departments")
    public Department createDepartment(@RequestBody Department d) { return departmentRepository.save(d); }

    @PutMapping("/departments/{id}")
    public ResponseEntity<?> updateDepartment(@PathVariable Long id, @RequestBody Department d) {
        return departmentRepository.findById(id).map(existing -> {
            existing.setName(d.getName());
            departmentRepository.save(existing);
            return ResponseEntity.ok(existing);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/departments/{id}")
    public ResponseEntity<?> deleteDepartment(@PathVariable Long id) {
        departmentRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    // Export endpoints are handled by ExportController (/api/admin/reports/...)
}
