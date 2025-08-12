package com.calipelasaisamhitha.taskmanager.dto;

import com.calipelasaisamhitha.taskmanager.enums.Priority;
import com.calipelasaisamhitha.taskmanager.enums.Status;

import java.util.Date;

public class TaskRequestDto {
    private long taskId;
    private String title;
    private Priority priority;
    private String description;
    private Date dueDate;
    private Status status;


    public TaskRequestDto(long taskId, String title, Priority priority, String description, Date dueDate) {
        this.taskId = taskId;
        this.title = title;
        this.priority = priority;
        this.description = description;
        this.dueDate = dueDate;
    }

    public TaskRequestDto(String title, Priority priority, String description, Date dueDate,Status status) {

        this.title = title;
        this.priority = priority;
        this.description = description;
        this.dueDate = dueDate;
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

    public long getTaskId() {
        return taskId;
    }

    public void setTaskId(long taskId) {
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
    public TaskRequestDto() {
    }
}
