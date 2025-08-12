package com.calipelasaisamhitha.taskmanager.controller;

import com.calipelasaisamhitha.taskmanager.dto.TaskRequestDto;
import com.calipelasaisamhitha.taskmanager.dto.TaskResponseDto;
import com.calipelasaisamhitha.taskmanager.enums.Priority;
import com.calipelasaisamhitha.taskmanager.enums.Status;
import com.calipelasaisamhitha.taskmanager.exception.TaskNotFoundException;
import com.calipelasaisamhitha.taskmanager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1")
public class TaskController {

    @Autowired
    TaskService taskService;
    @PostMapping("/tasks")
    public ResponseEntity<List<TaskResponseDto>> addTasks(@RequestBody List<TaskRequestDto>
                                                                taskRequestDto) {
        List<TaskResponseDto> taskResponseDto=taskService.addTasks(taskRequestDto);
        return new ResponseEntity<List<TaskResponseDto>>(taskResponseDto, HttpStatus.OK);
    }

    @DeleteMapping("/tasks")
    public ResponseEntity<String> removeTasks(@RequestBody List<TaskRequestDto>
                                                                  taskRequestDto) {
      taskService.removeTasks(taskRequestDto);
        return ResponseEntity.ok("Records Deleted Successfully");
    }

    @GetMapping("/tasks")
    public ResponseEntity<List<TaskResponseDto>> getTasks(@RequestParam Status status, @RequestParam Priority priority) {


        if(null!=status && null!=priority)
        {
            return mapper(taskService.getTasks(status,priority));
        }
        else if(null!=status)
        {
           return mapper(taskService.getTasks(status));
        }
        else if(null!=priority)
        {
            return mapper(taskService.getTasks(priority));
        }
        else {
           return mapper(taskService.getTasks());
        }
    }

    @PutMapping("/tasks")
    public ResponseEntity<List<TaskResponseDto>> updateTasks(@RequestBody List<TaskRequestDto>
                                                      taskRequestDto) {
        List<TaskResponseDto> taskResponseDtos= taskService.updateTasks(taskRequestDto);
        return new ResponseEntity<>(taskResponseDtos,HttpStatus.OK);
    }



    private ResponseEntity<List<TaskResponseDto>> mapper(List<TaskResponseDto> taskResponseDtos)
    {
        return new ResponseEntity<>(taskResponseDtos,HttpStatus.OK);
    }

    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<String> removeTasksById(@PathVariable Long id) throws TaskNotFoundException {
        taskService.removeTasksById(id);
        return ResponseEntity.ok("Record Deleted Successfully");
    }

}
