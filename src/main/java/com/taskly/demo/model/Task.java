package com.taskly.demo.model;

import jakarta.validation.constraints.NotBlank;

public class Task {
    private String id;

    @NotBlank(message = "Title is required")
    private String title;
    
    private String description;
    private String status; // e.g. "todo", "inprogress", "done"
    private String priority; // e.g. "low", "medium", "high"

    // Default constructor
    public Task() {}

    public Task(String id, String title, String description, String status, String priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}
