
package com.calipelasaisamhitha.taskmanager.service;
import com.calipelasaisamhitha.taskmanager.dto.TaskRequestDto;
import com.calipelasaisamhitha.taskmanager.dto.TaskResponseDto;
import com.calipelasaisamhitha.taskmanager.entity.Task;
import com.calipelasaisamhitha.taskmanager.enums.Priority;
import com.calipelasaisamhitha.taskmanager.enums.Status;
import com.calipelasaisamhitha.taskmanager.repository.TaskRepository;
import com.calipelasaisamhitha.taskmanager.service.impl.TaskServiceImplementation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.text.SimpleDateFormat;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    @InjectMocks
    private TaskServiceImplementation taskService;

    @Mock
    private TaskRepository taskRepository;

    private List<TaskRequestDto> requestList;
    private List<Task> taskList;
    private Date dueDate;

    @BeforeEach
    public void setUp() throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        dueDate = sdf.parse("2025-08-31");

        TaskRequestDto req = new TaskRequestDto("First Assignment", Priority.HIGH, "LLD Work", dueDate, Status.INPROGRESS);
        requestList = List.of(req);

        Task task = new Task("First Assignment", Priority.HIGH, "LLD Work", dueDate, Status.INPROGRESS);
        task.setTaskId(1L);
        taskList = List.of(task);
    }

    @Test
    public void testAddTasks() {
        when(taskRepository.saveAll(anyList())).thenReturn(taskList);
        List<TaskResponseDto> response = taskService.addTasks(requestList);

        assertNotNull(response);
        assertEquals(1, response.size());
        assertEquals("First Assignment", response.get(0).getTitle());
    }

    @Test
    public void testRemoveTasks() {
        doNothing().when(taskRepository).deleteAll(anyList());
        assertDoesNotThrow(() -> taskService.removeTasks(requestList));
        verify(taskRepository, times(1)).deleteAll(anyList());
    }

    @Test
    public void testGetAllTasks() {
        when(taskRepository.findAll()).thenReturn(taskList);
        List<TaskResponseDto> result = taskService.getTasks();

        assertEquals(1, result.size());
        assertEquals("LLD Work", result.get(0).getDescription());
    }

    @Test
    public void testGetTasksByStatus() {
        when(taskRepository.findByStatus(Status.INPROGRESS)).thenReturn(taskList);
        List<TaskResponseDto> result = taskService.getTasks(Status.INPROGRESS);

        assertEquals(1, result.size());
        assertEquals(Status.INPROGRESS, result.get(0).getStatus());
    }

    @Test
    public void testGetTasksByPriority() {
        when(taskRepository.findByPriority(Priority.HIGH)).thenReturn(taskList);
        List<TaskResponseDto> result = taskService.getTasks(Priority.HIGH);

        assertEquals(1, result.size());
        assertEquals(Priority.HIGH, result.get(0).getPriority());
    }

    @Test
    public void testGetTasksByStatusAndPriority() {
        when(taskRepository.findByStatusAndPriority(Status.INPROGRESS, Priority.HIGH)).thenReturn(taskList);
        List<TaskResponseDto> result = taskService.getTasks(Status.INPROGRESS, Priority.HIGH);

        assertEquals(1, result.size());
    }

    @Test
    public void testUpdateTasks() {
        when(taskRepository.saveAll(anyList())).thenReturn(taskList);
        List<TaskResponseDto> result = taskService.updateTasks(requestList);

        assertEquals(1, result.size());
        assertEquals("First Assignment", result.get(0).getTitle());
    }

    @Test
    public void testRemoveTasksById() {
        Long taskId = 1L;
        doNothing().when(taskRepository).deleteById(taskId);

        taskService.removeTasksById(taskId);
        verify(taskRepository, times(1)).deleteById(taskId);
    }
}
