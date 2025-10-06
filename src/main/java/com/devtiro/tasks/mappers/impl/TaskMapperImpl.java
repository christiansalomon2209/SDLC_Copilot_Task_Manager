package com.devtiro.tasks.mappers.impl;

import com.devtiro.tasks.domain.dto.TaskDto;
import com.devtiro.tasks.domain.entities.Task;
import com.devtiro.tasks.mappers.TaskMapper;
import org.springframework.stereotype.Component;

/**
 * Implementation of TaskMapper for converting between Task and TaskDto.
 */
@Component
public class TaskMapperImpl implements TaskMapper {

    /**
     * Maps a TaskDto to a Task entity.
     * @param taskDto the DTO to map from
     * @return the mapped Task entity
     */
    @Override
    public Task fromDto(TaskDto taskDto) {
        return new Task(
                taskDto.id(),
                taskDto.title(),
                taskDto.description(),
                taskDto.dueDate(),
                taskDto.status(),
                taskDto.priority(),
                null, // Parent TaskList, not set here
                null, // Subtasks, not set here
                null  // Other fields, not set here
        );
    }

    /**
     * Maps a Task entity to a TaskDto.
     * @param task the entity to map from
     * @return the mapped TaskDto
     */
    @Override
    public TaskDto toDto(Task task) {
        return new TaskDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                task.getPriority(),
                task.getStatus()
        );
    }

}
