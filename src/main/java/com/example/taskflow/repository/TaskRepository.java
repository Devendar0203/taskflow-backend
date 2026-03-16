package com.example.taskflow.repository;

import com.example.taskflow.entity.Task;
import com.example.taskflow.entity.User;
import com.example.taskflow.entity.Group;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    // tasks assigned to a user
    List<Task> findByUser(User user);

    // tasks inside a group
    List<Task> findByGroup(Group group);
}