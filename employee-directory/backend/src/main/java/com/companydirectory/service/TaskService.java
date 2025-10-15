package com.companydirectory.service;

import com.companydirectory.model.Task;
import com.companydirectory.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) { this.taskRepository = taskRepository; }

    public Task create(Task t) { return taskRepository.save(t); }
    public Task update(Task t) { return taskRepository.save(t); }
    public List<Task> findByAssignedTo(Long employeeId) { return taskRepository.findByAssignedToId(employeeId); }
}
