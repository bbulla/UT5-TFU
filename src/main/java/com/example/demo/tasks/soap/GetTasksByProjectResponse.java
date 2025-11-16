package com.example.demo.tasks.soap;

import jakarta.xml.bind.annotation.*;
import java.util.List;

@XmlRootElement(
        name = "GetTasksByProjectResponse",
        namespace = "http://example.com/tfu/tasks"
)
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
        name = "GetTasksByProjectResponse",
        namespace = "http://example.com/tfu/tasks"
)
public class GetTasksByProjectResponse {

    @XmlElement(name = "task", namespace = "http://example.com/tfu/tasks")
    private List<TaskSoapDto> tasks;

    public List<TaskSoapDto> getTasks() {
        return tasks;
    }

    public void setTasks(List<TaskSoapDto> tasks) {
        this.tasks = tasks;
    }
}
