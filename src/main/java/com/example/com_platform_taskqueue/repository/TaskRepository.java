package com.example.com_platform_taskqueue.repository;

import com.example.com_platform_taskqueue.models.Task;
import com.example.com_platform_taskqueue.models.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(TaskStatus status);
}
