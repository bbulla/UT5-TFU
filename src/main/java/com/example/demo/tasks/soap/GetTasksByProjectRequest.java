package com.example.demo.tasks.soap;

import jakarta.xml.bind.annotation.*;

@XmlRootElement(
        name = "GetTasksByProjectRequest",
        namespace = "http://example.com/tfu/tasks"
)
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
        name = "GetTasksByProjectRequest",
        namespace = "http://example.com/tfu/tasks"
)
public class GetTasksByProjectRequest {

    @XmlElement(namespace = "http://example.com/tfu/tasks")
    private Long projectId;

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }
}