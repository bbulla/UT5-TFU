package com.example.demo.projects.service;

import com.example.demo.shared.exception.CustomException;
import com.example.demo.projects.entity.Project;
import com.example.demo.projects.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository repository;

    public ProjectService(ProjectRepository repository) {
        this.repository = repository;
    }

    public List<Project> getAll() {
        return repository.findAll();
    }

    public Project getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new CustomException("Project not found"));
    }

    public Project create(Project project) {
        return repository.save(project);
    }

    public void assignUser(Long projectId, Long userId) {
        Project project = getById(projectId);
        project.setOwnerUserId(userId);
        repository.save(project);
    }
}

