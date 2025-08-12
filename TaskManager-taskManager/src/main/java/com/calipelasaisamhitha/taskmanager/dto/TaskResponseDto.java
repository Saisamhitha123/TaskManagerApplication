package com.calipelasaisamhitha.taskmanager.dto;

import com.calipelasaisamhitha.taskmanager.enums.Priority;
import com.calipelasaisamhitha.taskmanager.enums.Status;

import java.util.Date;

public class TaskResponseDto {
    private long taskId;
    private String title;
    private Priority priority;
    private String description;
    private Date dueDate;
    private Status status;

    public TaskResponseDto(TaskResponseDtoBuilder taskResponseDtoBuilder) {
        this.taskId = taskResponseDtoBuilder.taskId;
        this.title = taskResponseDtoBuilder.title;
        this.priority = taskResponseDtoBuilder.priority;
        this.description=taskResponseDtoBuilder.description;
        this.dueDate=taskResponseDtoBuilder.dueDate;
        this.status=taskResponseDtoBuilder.status;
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

    public static class TaskResponseDtoBuilder
    {
        private long taskId;
        private String title;
        private Priority priority;
        private String description;
        private Date dueDate;
        private Status status;

        public long getTaskId() {
            return taskId;
        }

        public TaskResponseDtoBuilder setTaskId(long taskId) {
            this.taskId = taskId;
            return this;
        }

        public String getTitle() {
            return title;
        }


        public String getDescription() {
            return description;
        }

        public TaskResponseDtoBuilder setDescription(String description) {
            this.description = description;
            return this;
        }

        public Date getDueDate() {
            return dueDate;
        }

        public TaskResponseDtoBuilder setDueDate(Date dueDate) {
            this.dueDate = dueDate;
            return this;
        }

        public TaskResponseDtoBuilder setTitle(String title) {
            this.title = title;
            return this;
        }

        public Priority getPriority() {
            return priority;
        }

        public TaskResponseDtoBuilder setPriority(Priority priority) {
            this.priority = priority;
            return  this;
        }

        public Status getStatus() {
            return status;
        }

        public TaskResponseDtoBuilder setStatus(Status status) {
            this.status = status;
            return  this;
        }


        public TaskResponseDto build()
        {
            return new TaskResponseDto(this);
        }
    }
}
