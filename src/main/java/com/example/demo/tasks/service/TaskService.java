package com.example.demo.tasks.service;

import com.example.demo.shared.exception.CustomException;
import com.example.demo.tasks.entity.Task;
import com.example.demo.tasks.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getAll() {
        return repository.findAll();
    }

    public List<Task> getByProject(Long projectId) {
        return repository.findByProjectId(projectId);
    }

    public Task create(Task task) {
        return repository.save(task);
    }

    public void complete(Long id) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new CustomException("Task not found"));
        task.setStatus("completed");
        repository.save(task);
    }
}
