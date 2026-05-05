package com.solvd.itcompany.models;

public class Comment {

    private Long id;
    private Long taskId;
    private Long userId;
    private String text;

    public Comment() {}

    public Comment(Long id, Long taskId, Long userId, String text) {
        this.id = id;
        this.taskId = taskId;
        this.userId = userId;
        this.text = text;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getTaskId() { return taskId; }
    public void setTaskId(Long taskId) { this.taskId = taskId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    @Override
    public String toString() {
        return "Comment{id=" + id + ", taskId=" + taskId + ", userId=" + userId + ", text='" + text + "'}";
    }
}
