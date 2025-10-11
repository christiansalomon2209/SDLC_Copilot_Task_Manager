package com.devtiro.tasks.services;

import com.devtiro.tasks.domain.entities.Task;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskService {
    List<Task> listTasks(UUID taskListId);
    List<Task> listAllTasks();
    Task createTask(UUID taskListId, Task task);
    Task createTask(Task task);
    Optional<Task> getTask(UUID taskId);
    Task updateTask(UUID taskId, Task task);
    void deleteTask(UUID taskId);
}
