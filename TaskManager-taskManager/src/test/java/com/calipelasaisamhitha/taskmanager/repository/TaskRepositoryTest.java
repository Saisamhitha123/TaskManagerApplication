package com.calipelasaisamhitha.taskmanager.repository;

import com.calipelasaisamhitha.taskmanager.entity.Task;
import com.calipelasaisamhitha.taskmanager.enums.Priority;
import com.calipelasaisamhitha.taskmanager.enums.Status;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.text.SimpleDateFormat;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class TaskRepositoryTest {

    @Autowired
    private TaskRepository taskRepository;

    private Task task1;
    private Task task2;
    private Task task3;

    // Utility method to convert String to java.util.Date
    private Date parseDate(String dateStr) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
        } catch (Exception e) {
            throw new RuntimeException("Invalid date format: " + dateStr);
        }
    }

    @BeforeEach
    void setUp() {
        task1 = new Task();
        task1.setTitle("Task A");
        task1.setDescription("Description A");
        task1.setDueDate(parseDate("2025-08-08"));
        task1.setStatus(Status.INPROGRESS);
        task1.setPriority(Priority.HIGH);

        task2 = new Task();
        task2.setTitle("Task B");
        task2.setDescription("Description B");
        task2.setDueDate(parseDate("2025-08-09"));
        task2.setStatus(Status.INPROGRESS);
        task2.setPriority(Priority.HIGH);

        task3 = new Task();
        task3.setTitle("Task C");
        task3.setDescription("Description C");
        task3.setDueDate(parseDate("2025-08-10"));
        task3.setStatus(Status.INPROGRESS);
        task3.setPriority(Priority.HIGH);

        taskRepository.saveAll(Arrays.asList(task1, task2, task3));
    }

    @Test
    @DisplayName("Should find tasks by status")
    void testFindByStatus() {
        List<Task> result = taskRepository.findByStatus(Status.INPROGRESS);
        assertThat(result).hasSize(3);
        assertThat(result).extracting(Task::getTitle).containsExactlyInAnyOrder("Task A", "Task B","Task C");
    }

    @Test
    @DisplayName("Should find tasks by priority")
    void testFindByPriority() {
        List<Task> result = taskRepository.findByPriority(Priority.HIGH);

        assertThat(result).hasSize(3);
        assertThat(result).extracting(Task::getTitle).containsExactlyInAnyOrder("Task A","Task B", "Task C");
    }

    @Test
    @DisplayName("Should find tasks by status and priority")
    void testFindByStatusAndPriority() {
        List<Task> result = taskRepository.findByStatusAndPriority(Status.INPROGRESS, Priority.HIGH);

        assertThat(result).hasSize(3);
        assertThat(result.get(0).getTitle()).isEqualTo("Task A");
    }
}
