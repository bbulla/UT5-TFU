package com.example.demo.projects.controller;

import com.example.demo.projects.entity.Project;
import com.example.demo.projects.service.ProjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    @GetMapping
    public List<Project> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Project getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Project create(@RequestBody Project project) {
        return service.create(project);
    }

    @PutMapping("/{projectId}/assign/{userId}")
    public void assignUser(
            @PathVariable Long projectId,
            @PathVariable Long userId
    ) {
        service.assignUser(projectId, userId);
    }
}
