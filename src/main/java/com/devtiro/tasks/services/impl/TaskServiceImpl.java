package com.devtiro.tasks.services.impl;

import com.devtiro.tasks.domain.entities.Task;
import com.devtiro.tasks.domain.entities.TaskList;
import com.devtiro.tasks.domain.entities.TaskPriority;
import com.devtiro.tasks.domain.entities.TaskStatus;
import com.devtiro.tasks.repositories.TaskListRepository;
import com.devtiro.tasks.repositories.TaskRepository;
import com.devtiro.tasks.services.TaskService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskListRepository taskListRepository;

    public TaskServiceImpl(TaskRepository taskRepository, TaskListRepository taskListRepository) {
        this.taskRepository = taskRepository;
        this.taskListRepository = taskListRepository;
    }

    @Override
    public List<Task> listTasks(UUID taskListId) {
        return taskRepository.findByTaskListId(taskListId);
    }

    @Override
    public List<Task> listAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task createTask(UUID taskListId, Task task) {
        if(null != task.getId()) {
            throw new IllegalArgumentException("Task already has an ID!");
        }

        TaskPriority taskPriority = Optional.ofNullable(task.getPriority())
                .orElse(TaskPriority.MEDIUM);

        TaskStatus taskStatus = TaskStatus.TODO;

        TaskList taskList = taskListRepository.findById(taskListId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Task List ID provided!"));

        LocalDateTime now = LocalDateTime.now();
        Task taskToSave = new Task(
                null,
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                taskStatus,
                taskPriority,
                taskList,
                now,
                now
        );

        return taskRepository.save(taskToSave);
    }

    @Override
    public Task createTask(Task task) {
        // Get or create a default task list
        List<TaskList> taskLists = taskListRepository.findAll();
        TaskList defaultTaskList;
        
        if (taskLists.isEmpty()) {
            // Create a default task list if none exists
            defaultTaskList = new TaskList(
                null,
                "Default Task List",
                "Auto-generated default task list",
                null,
                LocalDateTime.now(),
                LocalDateTime.now()
            );
            defaultTaskList = taskListRepository.save(defaultTaskList);
        } else {
            defaultTaskList = taskLists.get(0);
        }
        
        return createTask(defaultTaskList.getId(), task);
    }

    @Override
    public Optional<Task> getTask(UUID taskId) {
        return taskRepository.findById(taskId);
    }

    @Override
    public Task updateTask(UUID taskId, Task task) {
        if(null == task.getId()) {
            throw new IllegalArgumentException("Task must have an ID");
        }

        if(!Objects.equals(task.getId(), taskId)) {
            throw new IllegalArgumentException("Attempting to change task ID, this is not permitted!");
        }

        Task existingTask = taskRepository.findById(taskId).orElseThrow(() ->
                new IllegalArgumentException("Task not found!"));

        // Update fields while preserving relationships and metadata
        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setDueDate(task.getDueDate());
        
        // Allow status updates
        if(task.getStatus() != null) {
            existingTask.setStatus(task.getStatus());
        }
        
        // Allow priority updates
        if(task.getPriority() != null) {
            existingTask.setPriority(task.getPriority());
        }
        
        existingTask.setUpdated(LocalDateTime.now());
        return taskRepository.save(existingTask);
    }

    @Override
    public void deleteTask(UUID taskId) {
        if(!taskRepository.existsById(taskId)) {
            throw new IllegalArgumentException("Task not found!");
        }
        taskRepository.deleteById(taskId);
    }

}
