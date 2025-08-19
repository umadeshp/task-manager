package com.example.taskmanagement.repository;

import com.example.taskmanagement.entitiy.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
