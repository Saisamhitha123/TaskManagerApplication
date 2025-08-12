package com.calipelasaisamhitha.taskmanager.service.impl;

import com.calipelasaisamhitha.taskmanager.dto.TaskRequestDto;
import com.calipelasaisamhitha.taskmanager.dto.TaskResponseDto;
import com.calipelasaisamhitha.taskmanager.entity.Task;
import com.calipelasaisamhitha.taskmanager.enums.Priority;
import com.calipelasaisamhitha.taskmanager.enums.Status;
import com.calipelasaisamhitha.taskmanager.exception.TaskNotFoundException;
import com.calipelasaisamhitha.taskmanager.repository.TaskRepository;
import com.calipelasaisamhitha.taskmanager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TaskServiceImplementation implements TaskService {

    @Autowired
    TaskRepository taskRepository;
    @Override
    public List<TaskResponseDto> addTasks(List<TaskRequestDto> taskRequestDto) {
      List<Task> tasks=mapToObj(taskRequestDto);
      tasks=taskRepository.saveAll(tasks);
      return mapToResponse(tasks);

    }

    @Override
    public void removeTasks(List<TaskRequestDto> taskRequestDto) {
        List<Task> tasks=mapToObj(taskRequestDto);
        taskRepository.deleteAll(tasks);
    }

    @Override
    public List<TaskResponseDto> getTasks() {
        List<Task> tasks=taskRepository.findAll();
        List<TaskResponseDto> taskResponseDtos=mapToResponse(tasks);
        return taskResponseDtos;
    }

    @Override
    public List<TaskResponseDto> getTasks(Status status) {
        List<Task> tasks=taskRepository.findByStatus(status);
        List<TaskResponseDto> taskResponseDtos=mapToResponse(tasks);
        return taskResponseDtos;
    }

    @Override
    public List<TaskResponseDto> getTasks(Priority priority) {
        List<Task> tasks=taskRepository.findByPriority(priority);
        List<TaskResponseDto> taskResponseDtos=mapToResponse(tasks);
        return taskResponseDtos;
    }

    @Override
    public List<TaskResponseDto> getTasks(Status status,Priority priority) {
        List<Task> tasks=taskRepository.findByStatusAndPriority(status,priority);
        List<TaskResponseDto> taskResponseDtos=mapToResponse(tasks);
        return taskResponseDtos;
    }

    @Override
    public List<TaskResponseDto> updateTasks(List<TaskRequestDto> taskRequestDto) {
        List<Task> tasks=mapToObj(taskRequestDto);
        tasks=taskRepository.saveAll(tasks);
        return mapToResponse(tasks);

    }

    @Override
    public void removeTasksById(Long id) throws TaskNotFoundException {
        Optional<Task> task=taskRepository.findById(id);
        if(task.isEmpty()) {
         throw new TaskNotFoundException("Task Not Found with id"+id) ;
        }
        taskRepository.deleteById(id);
    }



    private List<Task> mapToObj(List<TaskRequestDto> taskRequestDto)
    {
        List<Task> tasks=taskRequestDto.stream().map(t->new Task(t.getTitle(),t.getPriority(),t.getDescription(),t.getDueDate(),t.getStatus())).collect(Collectors.toList());
        return tasks;
    }

    private List<TaskResponseDto> mapToResponse(List<Task> task)
    {
       return task.stream().map(t->new TaskResponseDto.TaskResponseDtoBuilder().setTaskId(t.getTaskId())
                .setTitle(t.getTitle()).setPriority(t.getPriority()).setDescription(t.getDescription()).setDueDate(t.getDueDate()).setStatus(t.getStatus()).build()).collect(Collectors.toList());

    }
}
