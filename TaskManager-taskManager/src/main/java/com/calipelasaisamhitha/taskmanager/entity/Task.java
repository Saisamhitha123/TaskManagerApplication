package com.calipelasaisamhitha.taskmanager.entity;

import com.calipelasaisamhitha.taskmanager.enums.Priority;
import com.calipelasaisamhitha.taskmanager.enums.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jdk.jshell.Snippet;

import java.util.Date;

@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long taskId;
    @NotBlank(message = "Title is required")
    @Size(min = 3, max = 100, message = "Title must be between 3 and 100 characters")
    private String title;
    @Enumerated(EnumType.STRING)
    private Priority priority;
    private String description;
    private Date dueDate;
    @Enumerated(EnumType.STRING)
    private Status status;



    public Task() {
    }

    public Task(Long taskId, String title, Priority priority,String description,Date dueDate,Status status) {
        this.taskId = taskId;
        this.title = title;
        this.priority = priority;
        this.description=description;
        this.dueDate=dueDate;
        this.status=status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public Task(String title, Priority priority,String description,Date dueDate,Status status) {
        this.title = title;
        this.priority = priority;
        this.description=description;
        this.dueDate=dueDate;
        this.status=status;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
