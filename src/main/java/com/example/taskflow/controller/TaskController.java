package com.example.taskflow.controller;

import com.example.taskflow.dto.TaskDTO;
import com.example.taskflow.entity.Task;
import com.example.taskflow.entity.enums.TaskStatus;
import com.example.taskflow.service.TaskService;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.example.taskflow.dto.ProjectProgressDTO;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Create task
    @PostMapping
    public TaskDTO createTask(Authentication authentication,
                              @RequestBody Task task) {

        String email = authentication.getName();
        return taskService.createTask(email, task);
    }

    // Get my tasks
    @GetMapping
    public List<TaskDTO> getMyTasks(Authentication authentication) {

        String email = authentication.getName();
        return taskService.getUserTasks(email);
    }

    // Update task
    @PutMapping("/{id}")
    public TaskDTO updateTask(@PathVariable Long id,
                              @RequestBody Task task) {

        return taskService.updateTask(id, task);
    }

    // Update status
    @PatchMapping("/{id}/status")
    public TaskDTO updateStatus(@PathVariable Long id,
                                @RequestParam TaskStatus status) {

        return taskService.updateStatus(id, status);
    }

    // Delete task
    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {

        taskService.deleteTask(id);
        return "Task deleted successfully";
    }

    // Assign task
    @PostMapping("/{taskId}/assign/{userId}")
    public TaskDTO assignTask(@PathVariable Long taskId,
                              @PathVariable Long userId) {

        return taskService.assignTask(taskId, userId);
    }

    // Get tasks by group
    @GetMapping("/group/{groupId}")
    public List<TaskDTO> getTasksByGroup(@PathVariable Long groupId) {

        return taskService.getTasksByGroup(groupId);
    }
    @GetMapping("/project/{groupId}/progress")
    public ProjectProgressDTO getProjectProgress(@PathVariable Long groupId) {

        return taskService.getProjectProgress(groupId);
    }
}