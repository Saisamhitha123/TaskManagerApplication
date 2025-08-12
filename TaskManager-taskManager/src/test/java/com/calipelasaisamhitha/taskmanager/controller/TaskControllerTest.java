package com.calipelasaisamhitha.taskmanager.controller;

import com.calipelasaisamhitha.taskmanager.dto.TaskRequestDto;
import com.calipelasaisamhitha.taskmanager.dto.TaskResponseDto;
import com.calipelasaisamhitha.taskmanager.enums.Priority;
import com.calipelasaisamhitha.taskmanager.enums.Status;
import com.calipelasaisamhitha.taskmanager.service.TaskService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

@SpringBootTest
@AutoConfigureMockMvc
public class TaskControllerTest {

    private MockMvc _mockMvc;

    @Mock
    private TaskService taskService;

    @InjectMocks
    private TaskController taskController;

    private ObjectMapper objectMapper;

    private List<TaskRequestDto> taskRequestDtos;
    private List<TaskResponseDto> taskResponseDtos;

    @BeforeEach
    public void setup() throws ParseException {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        _mockMvc = MockMvcBuilders.standaloneSetup(taskController).build();

        taskRequestDtos = new ArrayList<>();
        taskResponseDtos = new ArrayList<>();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date dueDate = sdf.parse("2025-08-31");
        // TaskRequestDto uses constructor
        TaskRequestDto requestDto = new TaskRequestDto("First Assignment", Priority.HIGH, "Assignment is based on LLD",
                dueDate,
                Status.INPROGRESS
        );

        taskRequestDtos.add(requestDto);

        // TaskResponseDto uses builder
        TaskResponseDto responseDto = new TaskResponseDto.TaskResponseDtoBuilder()
                .setTitle("First Assignment")
                .setPriority(Priority.HIGH)
                .setDescription("Assignment is based on LLD")
                .setDueDate(dueDate)
                .setStatus(Status.INPROGRESS)
                .build();

        taskResponseDtos.add(responseDto);
    }

    @Test
    public void testAddTasks() throws Exception {
        when(taskService.addTasks(taskRequestDtos)).thenReturn(taskResponseDtos);

        String json = objectMapper.writeValueAsString(taskRequestDtos);

        _mockMvc.perform(post("/v1/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andDo(print());
    }

    @Test
    public void testGetTasks() throws Exception {
        when(taskService.getTasks()).thenReturn(taskResponseDtos);

        _mockMvc.perform(get("/v1/tasks").param("status",Status.INPROGRESS.toString()).param("priority",Priority.HIGH.toString()))
                .andExpect(status().isOk())
                .andDo(print());
    }


    @Test
    public void testDeleteTasks() throws Exception {
        String json = objectMapper.writeValueAsString(taskRequestDtos);

        _mockMvc.perform(delete("/v1/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(content().string("Records Deleted Successfully"))
                .andDo(print());

    }

    @Test
    public void testUpdateTasks() throws Exception {
        String json = objectMapper.writeValueAsString(taskRequestDtos);

        _mockMvc.perform(put("/v1/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andDo(print());

    }

    @Test
    public void testDeleteTasksById() throws Exception {

        _mockMvc.perform(delete("/v1/tasks/1"))
                .andExpect(status().isOk())
                .andDo(print());

    }
}
