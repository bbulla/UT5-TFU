package com.example.demo.tasks.controller;

import com.example.demo.tasks.entity.Task;
import com.example.demo.tasks.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping
    public List<Task> getAll() {
        return service.getAll();
    }

    @GetMapping("/project/{projectId}")
    public List<Task> getByProject(@PathVariable Long projectId) {
        return service.getByProject(projectId);
    }

    @PostMapping
    public Task create(@RequestBody Task task) {
        return service.create(task);
    }

    @PostMapping("/{taskId}/complete")
    public void complete(@PathVariable Long taskId) {
        service.complete(taskId);
    }
}

