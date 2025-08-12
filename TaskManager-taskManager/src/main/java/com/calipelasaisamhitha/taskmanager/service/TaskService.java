package com.calipelasaisamhitha.taskmanager.service;

import com.calipelasaisamhitha.taskmanager.dto.TaskRequestDto;
import com.calipelasaisamhitha.taskmanager.dto.TaskResponseDto;
import com.calipelasaisamhitha.taskmanager.enums.Priority;
import com.calipelasaisamhitha.taskmanager.enums.Status;
import com.calipelasaisamhitha.taskmanager.exception.TaskNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface TaskService {
    public List<TaskResponseDto> addTasks(List<TaskRequestDto> taskRequestDto);
    public void removeTasks(List<TaskRequestDto> taskRequestDto);
    public List<TaskResponseDto> getTasks();
    public List<TaskResponseDto> getTasks(Status status);
    public List<TaskResponseDto> getTasks(Priority priority);
    public List<TaskResponseDto> getTasks(Status status,Priority priority);
    public List<TaskResponseDto> updateTasks(List<TaskRequestDto> taskRequestDto);
    public void removeTasksById(Long id) throws TaskNotFoundException;
}
