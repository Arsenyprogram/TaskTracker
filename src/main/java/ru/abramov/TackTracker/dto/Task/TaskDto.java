package ru.abramov.TackTracker.dto.Task;

import ru.abramov.TackTracker.util.Priority;
import ru.abramov.TackTracker.util.Status;

import java.time.LocalDateTime;

public class TaskDto {

    private int id;

    private String title;

    private String description;

    private LocalDateTime deadline;

    private Status status;

    private Priority priority;

    public TaskDto() {
    }

    public TaskDto(int id, String title, String description, LocalDateTime deadline, Status status, Priority priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.status = status;
        this.priority = priority;
    }

    public TaskDto(String title, String description, LocalDateTime deadline, Status status, Priority priority) {
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.status = status;
        this.priority = priority;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public LocalDateTime getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDateTime deadline) {
        this.deadline = deadline;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }
}
