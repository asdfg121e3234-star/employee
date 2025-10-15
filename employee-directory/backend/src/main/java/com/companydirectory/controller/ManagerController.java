package com.companydirectory.controller;

import com.companydirectory.model.Project;
import com.companydirectory.model.Task;
import com.companydirectory.model.LeaveRequest;
import com.companydirectory.repository.ProjectRepository;
import com.companydirectory.repository.TaskRepository;
import com.companydirectory.repository.LeaveRequestRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/manager")
public class ManagerController {
    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final LeaveRequestRepository leaveRequestRepository;

    public ManagerController(ProjectRepository projectRepository, TaskRepository taskRepository, LeaveRequestRepository leaveRequestRepository) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.leaveRequestRepository = leaveRequestRepository;
    }

    @PostMapping("/projects")
    public Project createProject(@RequestBody Project p, Authentication auth) {
        // set createdBy later
        return projectRepository.save(p);
    }

    @PutMapping("/projects/{id}")
    public ResponseEntity<?> updateProject(@PathVariable Long id, @RequestBody Project p) {
        return projectRepository.findById(id).map(existing -> {
            existing.setTitle(p.getTitle());
            existing.setDescription(p.getDescription());
            existing.setStartDate(p.getStartDate());
            existing.setEndDate(p.getEndDate());
            existing.setStatus(p.getStatus());
            projectRepository.save(existing);
            return ResponseEntity.ok(existing);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/projects")
    public List<Project> listProjects(Authentication auth) { return projectRepository.findAll(); }

    @PostMapping("/tasks")
    public Task createTask(@RequestBody Task t) { return taskRepository.save(t); }

    @PutMapping("/tasks/{id}")
    public ResponseEntity<?> updateTask(@PathVariable Long id, @RequestBody Task t) {
        return taskRepository.findById(id).map(existing -> {
            existing.setTitle(t.getTitle());
            existing.setDescription(t.getDescription());
            existing.setStatus(t.getStatus());
            existing.setPriority(t.getPriority());
            existing.setDueDate(t.getDueDate());
            taskRepository.save(existing);
            return ResponseEntity.ok(existing);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/team")
    public List<?> team() { return List.of(); }

    @GetMapping("/leaves")
    public List<LeaveRequest> leaves() { return leaveRequestRepository.findAll(); }

    @PostMapping("/leaves/{id}/approve")
    public ResponseEntity<?> approveLeave(@PathVariable Long id) {
        return leaveRequestRepository.findById(id).map(lr -> {
            lr.setStatus(LeaveRequest.Status.APPROVED);
            leaveRequestRepository.save(lr);
            return ResponseEntity.ok(lr);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/leaves/{id}/reject")
    public ResponseEntity<?> rejectLeave(@PathVariable Long id) {
        return leaveRequestRepository.findById(id).map(lr -> {
            lr.setStatus(LeaveRequest.Status.REJECTED);
            leaveRequestRepository.save(lr);
            return ResponseEntity.ok(lr);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
