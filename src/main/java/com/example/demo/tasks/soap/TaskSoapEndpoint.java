package com.example.demo.tasks.soap;

import com.example.demo.tasks.entity.Task;
import com.example.demo.tasks.service.TaskService;
import org.springframework.ws.server.endpoint.annotation.*;

import java.util.stream.Collectors;

@Endpoint
public class TaskSoapEndpoint {

    private static final String NAMESPACE = "http://example.com/tfu/tasks";

    private final TaskService taskService;

    public TaskSoapEndpoint(TaskService taskService) {
        this.taskService = taskService;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "GetTasksByProjectRequest")
    @ResponsePayload
    public GetTasksByProjectResponse getTasksByProject(@RequestPayload GetTasksByProjectRequest request) {

        var tasks = taskService.getByProject(request.getProjectId());

        var response = new GetTasksByProjectResponse();
        response.setTasks(
                tasks.stream()
                        .map(t -> new TaskSoapDto(t.getId(), t.getTitle(), t.getStatus(), t.getProjectId()))
                        .collect(Collectors.toList())
        );

        return response;
    }
}
