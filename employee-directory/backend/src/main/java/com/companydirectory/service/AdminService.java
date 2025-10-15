package com.companydirectory.service;

import com.companydirectory.model.Department;
import com.companydirectory.model.Employee;
import com.companydirectory.repository.DepartmentRepository;
import com.companydirectory.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public AdminService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    public List<Employee> listEmployees() { return employeeRepository.findAll(); }
    public Employee createEmployee(Employee e) { return employeeRepository.save(e); }
    public Employee updateEmployee(Long id, Employee updated) {
        return employeeRepository.findById(id).map(existing -> {
            existing.setFirstName(updated.getFirstName());
            existing.setLastName(updated.getLastName());
            existing.setEmail(updated.getEmail());
            existing.setPhone(updated.getPhone());
            return employeeRepository.save(existing);
        }).orElseThrow();
    }
    public void deleteEmployee(Long id) { employeeRepository.deleteById(id); }

    public List<Department> listDepartments() { return departmentRepository.findAll(); }
    public Department createDepartment(Department d) { return departmentRepository.save(d); }
    public Department updateDepartment(Long id, Department d) {
        return departmentRepository.findById(id).map(existing -> {
            existing.setName(d.getName());
            return departmentRepository.save(existing);
        }).orElseThrow();
    }
    public void deleteDepartment(Long id) { departmentRepository.deleteById(id); }
}
