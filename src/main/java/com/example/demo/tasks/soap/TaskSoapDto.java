package com.example.demo.tasks.soap;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
        name = "TaskSoapDto",
        namespace = "http://example.com/tfu/tasks"
)
public class TaskSoapDto {

    @XmlElement(namespace = "http://example.com/tfu/tasks")
    private Long id;

    @XmlElement(namespace = "http://example.com/tfu/tasks")
    private String title;

    @XmlElement(namespace = "http://example.com/tfu/tasks")
    private String status;

    @XmlElement(namespace = "http://example.com/tfu/tasks")
    private Long projectId;

    public TaskSoapDto() {}

    public TaskSoapDto(Long id, String title, String status, Long projectId) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.projectId = projectId;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getStatus() { return status; }
    public Long getProjectId() { return projectId; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setStatus(String status) { this.status = status; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }
}