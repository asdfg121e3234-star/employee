package com.companydirectory.controller;

import com.companydirectory.model.Employee;
import com.companydirectory.model.Project;
import com.companydirectory.repository.EmployeeRepository;
import com.companydirectory.repository.ProjectRepository;
import com.companydirectory.util.FileStorageService;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.MalformedURLException;
import java.nio.file.Path;
import java.util.List;

@RestController
@RequestMapping("/api/public")
public class PublicController {
    private final EmployeeRepository employeeRepository;
    private final ProjectRepository projectRepository;
    private final FileStorageService fileStorageService;

    public PublicController(EmployeeRepository employeeRepository, ProjectRepository projectRepository, FileStorageService fileStorageService) {
        this.employeeRepository = employeeRepository;
        this.projectRepository = projectRepository;
        this.fileStorageService = fileStorageService;
    }

    @GetMapping("/employees")
    public List<Employee> searchEmployees(@RequestParam(required = false) String search) {
        if (search == null || search.isBlank()) return employeeRepository.findAll();
        return employeeRepository.findAll().stream().filter(e -> (e.getFirstName()+" "+e.getLastName()).toLowerCase().contains(search.toLowerCase()) || (e.getSkills()!=null && e.getSkills().toLowerCase().contains(search.toLowerCase())) ).toList();
    }

    @GetMapping("/projects")
    public List<Project> listProjects() { return projectRepository.findAll(); }

    @GetMapping("/files/{type}/{filename}")
    public ResponseEntity<Resource> serveFile(@PathVariable String type, @PathVariable String filename) throws MalformedURLException {
        Path p = fileStorageService.load(type, filename);
        Resource res = new UrlResource(p.toUri());
        return ResponseEntity.ok().body(res);
    }
}
