package com.companydirectory.service;

import com.companydirectory.model.LeaveRequest;
import com.companydirectory.model.Project;
import com.companydirectory.model.Task;
import com.companydirectory.repository.LeaveRequestRepository;
import com.companydirectory.repository.ProjectRepository;
import com.companydirectory.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManagerService {
    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final LeaveRequestRepository leaveRequestRepository;

    public ManagerService(ProjectRepository projectRepository, TaskRepository taskRepository, LeaveRequestRepository leaveRequestRepository) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.leaveRequestRepository = leaveRequestRepository;
    }

    public Project createProject(Project p) { return projectRepository.save(p); }
    public Project updateProject(Long id, Project p) { return projectRepository.findById(id).map(existing -> {
        existing.setTitle(p.getTitle()); existing.setDescription(p.getDescription()); existing.setStartDate(p.getStartDate()); existing.setEndDate(p.getEndDate()); existing.setStatus(p.getStatus()); return projectRepository.save(existing);
    }).orElseThrow(); }
    public List<Project> listProjects() { return projectRepository.findAll(); }

    public Task createTask(Task t) { return taskRepository.save(t); }
    public Task updateTask(Long id, Task t) { return taskRepository.findById(id).map(existing -> {
        existing.setTitle(t.getTitle()); existing.setDescription(t.getDescription()); existing.setStatus(t.getStatus()); existing.setPriority(t.getPriority()); existing.setDueDate(t.getDueDate()); return taskRepository.save(existing);
    }).orElseThrow(); }

    public List<LeaveRequest> listLeaves() { return leaveRequestRepository.findAll(); }
    public LeaveRequest approveLeave(Long id) { return leaveRequestRepository.findById(id).map(lr -> { lr.setStatus(LeaveRequest.Status.APPROVED); return leaveRequestRepository.save(lr); }).orElseThrow(); }
    public LeaveRequest rejectLeave(Long id) { return leaveRequestRepository.findById(id).map(lr -> { lr.setStatus(LeaveRequest.Status.REJECTED); return leaveRequestRepository.save(lr); }).orElseThrow(); }
}
