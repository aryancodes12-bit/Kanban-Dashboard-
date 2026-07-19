package com.taskly.demo.service;

import com.taskly.demo.model.Task;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TaskService {
    private final ConcurrentHashMap<String, Task> tasks = new ConcurrentHashMap<>();

    public TaskService() {
        // Pre-populate with initial data from the Stitch design mockup
        Task t1 = new Task(
                "1",
                "Design System Audit",
                "Review current UI components against new branding guidelines and document inconsistencies.",
                "todo",
                "high"
        );
        Task t2 = new Task(
                "2",
                "Client Onboarding Flow",
                "Draft initial wireframes for the new 3-step client onboarding wizard.",
                "todo",
                "medium"
        );
        Task t3 = new Task(
                "3",
                "Update API Documentation",
                "Add new endpoints for user management to the developer portal.",
                "todo",
                "medium"
        );
        Task t4 = new Task(
                "4",
                "User Authentication Module",
                "Implement OAuth2 flow and update database schemas for secure login.",
                "inprogress",
                "high"
        );
        Task t5 = new Task(
                "5",
                "Weekly Performance Report",
                "Gather analytics data from last week and compile into PDF presentation.",
                "inprogress",
                "medium"
        );
        Task t6 = new Task(
                "6",
                "Setup Staging Environment",
                "Provision servers and configure DNS for staging.app.com",
                "done",
                "medium"
        );

        tasks.put(t1.getId(), t1);
        tasks.put(t2.getId(), t2);
        tasks.put(t3.getId(), t3);
        tasks.put(t4.getId(), t4);
        tasks.put(t5.getId(), t5);
        tasks.put(t6.getId(), t6);
    }

    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks.values());
    }

    public Task createTask(Task task) {
        if (task.getId() == null || task.getId().isBlank()) {
            task.setId(UUID.randomUUID().toString());
        }
        if (task.getStatus() == null || task.getStatus().isBlank()) {
            task.setStatus("todo");
        }
        if (task.getPriority() == null || task.getPriority().isBlank()) {
            task.setPriority("medium");
        }
        tasks.put(task.getId(), task);
        return task;
    }

    public Optional<Task> moveTask(String id, String newStatus) {
        Task task = tasks.get(id);
        if (task != null) {
            task.setStatus(newStatus);
            return Optional.of(task);
        }
        return Optional.empty();
    }
}
