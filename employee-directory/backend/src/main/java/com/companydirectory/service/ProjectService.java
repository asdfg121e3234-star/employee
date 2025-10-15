package com.companydirectory.service;

import com.companydirectory.model.Project;
import com.companydirectory.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {
    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public Project create(Project p) { return projectRepository.save(p); }
    public Project update(Project p) { return projectRepository.save(p); }
    public List<Project> list() { return projectRepository.findAll(); }
}
