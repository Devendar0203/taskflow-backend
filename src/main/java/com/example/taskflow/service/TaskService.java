package com.example.taskflow.service;

import com.example.taskflow.entity.Task;
import com.example.taskflow.entity.User;
import com.example.taskflow.entity.Group;
import com.example.taskflow.entity.enums.TaskStatus;
import com.example.taskflow.repository.TaskRepository;
import com.example.taskflow.repository.UserRepository;
import com.example.taskflow.repository.GroupRepository;
import com.example.taskflow.dto.TaskDTO;
import com.example.taskflow.dto.ProjectProgressDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final GroupRepository groupRepository;

    public TaskService(TaskRepository taskRepository,
                       UserRepository userRepository,
                       GroupRepository groupRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.groupRepository = groupRepository;
    }

    // Convert Task → DTO
    private TaskDTO convertToDTO(Task task) {
        return new TaskDTO(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus().name(),
                task.getPriority().name(),
                task.getUser().getEmail()
        );
    }

    // Create task
    public TaskDTO createTask(String email, Task task) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        task.setUser(user);

        Task savedTask = taskRepository.save(task);

        return convertToDTO(savedTask);
    }

    // Get user tasks
    public List<TaskDTO> getUserTasks(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return taskRepository.findByUser(user)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Get group tasks
    public List<TaskDTO> getTasksByGroup(Long groupId) {

        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        return taskRepository.findByGroup(group)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Update full task
    public TaskDTO updateTask(Long id, Task updatedTask) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setPriority(updatedTask.getPriority());
        task.setStatus(updatedTask.getStatus());
        task.setDueDate(updatedTask.getDueDate());
        task.setReminderTime(updatedTask.getReminderTime());

        Task savedTask = taskRepository.save(task);

        return convertToDTO(savedTask);
    }

    // Update status
    public TaskDTO updateStatus(Long id, TaskStatus status) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setStatus(status);

        Task savedTask = taskRepository.save(task);

        return convertToDTO(savedTask);
    }

    // Assign task
    public TaskDTO assignTask(Long taskId, Long userId) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        task.setUser(user);

        Task savedTask = taskRepository.save(task);

        return convertToDTO(savedTask);
    }
    public ProjectProgressDTO getProjectProgress(Long groupId) {

        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        List<Task> tasks = taskRepository.findByGroup(group);

        int total = tasks.size();

        int todo = 0;
        int inProgress = 0;
        int done = 0;

        for (Task task : tasks) {

            switch (task.getStatus()) {

                case TODO:
                    todo++;
                    break;

                case IN_PROGRESS:
                    inProgress++;
                    break;

                case DONE:
                    done++;
                    break;
            }
        }

        double completion = total == 0 ? 0 : ((double) done / total) * 100;

        return new ProjectProgressDTO(total, todo, inProgress, done, completion);
    }

    // Delete task
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}