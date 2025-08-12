package com.calipelasaisamhitha.taskmanager.repository;

import com.calipelasaisamhitha.taskmanager.entity.Task;
import com.calipelasaisamhitha.taskmanager.enums.Priority;
import com.calipelasaisamhitha.taskmanager.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface TaskRepository extends JpaRepository<Task,Long> {
    public List<Task> findByStatus(Status value);

    public List<Task> findByPriority(Priority value);

    public List<Task> findByStatusAndPriority(Status status,Priority priority);
}
