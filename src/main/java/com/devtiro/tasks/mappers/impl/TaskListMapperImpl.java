package com.devtiro.tasks.mappers.impl;

import com.devtiro.tasks.domain.dto.TaskListDto;
import com.devtiro.tasks.domain.entities.Task;
import com.devtiro.tasks.domain.entities.TaskList;
import com.devtiro.tasks.domain.entities.TaskStatus;
import com.devtiro.tasks.mappers.TaskListMapper;
import com.devtiro.tasks.mappers.TaskMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of TaskListMapper for converting between TaskList and TaskListDto.
 */
@Component
public class TaskListMapperImpl implements TaskListMapper {

    private final TaskMapper taskMapper;

    /**
     * Constructor for dependency injection of TaskMapper.
     * @param taskMapper the mapper for Task and TaskDto
     */
    public TaskListMapperImpl(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

    /**
     * Maps a TaskListDto to a TaskList entity.
     * @param taskListDto the DTO to map from
     * @return the mapped TaskList entity
     */
    @Override
    public TaskList fromDto(TaskListDto taskListDto) {
        return new TaskList(
                taskListDto.id(),
                taskListDto.title(),
                taskListDto.description(),
                // Map each TaskDto to Task entity if tasks are present
                Optional.ofNullable(taskListDto.tasks())
                        .map(tasks -> tasks.stream()
                                .map(taskMapper::fromDto)
                                .toList()
                        ).orElse(null),
                null,
                null
        );
    }

    /**
     * Maps a TaskList entity to a TaskListDto.
     * @param taskList the entity to map from
     * @return the mapped TaskListDto
     */
    @Override
    public TaskListDto toDto(TaskList taskList) {
        return new TaskListDto(
                taskList.getId(),
                taskList.getTitle(),
                taskList.getDescription(),
                // Provide the number of tasks, or 0 if null
                Optional.ofNullable(taskList.getTasks())
                        .map(List::size)
                        .orElse(0),
                // Calculate progress as a double
                calculateTaskListProgress(taskList.getTasks()),
                // Map each Task entity to TaskDto if tasks are present
                Optional.ofNullable(taskList.getTasks())
                        .map(tasks ->
                                tasks.stream().map(taskMapper::toDto).toList()
                        ).orElse(null)
        );
    }

    /**
     * Calculates the progress of a task list as the ratio of closed tasks to total tasks.
     * @param tasks the list of tasks
     * @return the progress as a Double, or null if tasks is null
     */
    private Double calculateTaskListProgress(List<Task> tasks) {
        if(null == tasks) {
            return null;
        }

        // Count the number of tasks with status CLOSED
        long closedTaskCount = tasks.stream().filter(task ->
                TaskStatus.CLOSED == task.getStatus()
        ).count();

        return (double) closedTaskCount / tasks.size();
    }

}
