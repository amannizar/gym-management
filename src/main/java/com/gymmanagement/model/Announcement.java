package com.gymmanagement.model;

import java.time.LocalDateTime;

public class Announcement {
    private Integer id;
    private String title;
    private String message;
    private String priority;
    private LocalDateTime createdAt;
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String t) { this.title = t; }
    public String getMessage() { return message; }
    public void setMessage(String m) { this.message = m; }
    public String getPriority() { return priority; }
    public void setPriority(String p) { this.priority = p; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime c) { this.createdAt = c; }
}
