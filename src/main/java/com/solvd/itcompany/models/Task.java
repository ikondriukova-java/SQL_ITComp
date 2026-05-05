package com.solvd.itcompany.models;

public class Task {

    private Long id;
    private String title;
    private Long projectId;

    public Task() {}

    public Task(Long id, String title, Long projectId) {
        this.id = id;
        this.title = title;
        this.projectId = projectId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }

    @Override
    public String toString() {
        return "Task{id=" + id + ", title='" + title + "', projectId=" + projectId + "}";
    }
}
