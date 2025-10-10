package com.devtiro.tasks.mappers;

import com.devtiro.tasks.domain.dto.TaskDto;
import com.devtiro.tasks.domain.entities.Task;
import com.devtiro.tasks.domain.entities.TaskPriority;
import com.devtiro.tasks.domain.entities.TaskStatus;
import com.devtiro.tasks.mappers.impl.TaskMapperImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test class for TaskMapper to verify due date mapping functionality.
 */
class TaskMapperDueDateTest {

    private TaskMapperImpl taskMapper;

    @BeforeEach
    void setUp() {
        taskMapper = new TaskMapperImpl();
    }

    @Test
    void testToDtoWithDueDate() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        LocalDateTime dueDate = LocalDateTime.of(2025, 12, 25, 10, 30);
        LocalDateTime now = LocalDateTime.now();

        Task task = new Task();
        task.setId(taskId);
        task.setTitle("Task with Due Date");
        task.setDescription("Description");
        task.setDueDate(dueDate);
        task.setStatus(TaskStatus.TODO);
        task.setPriority(TaskPriority.HIGH);
        task.setCreated(now);
        task.setUpdated(now);

        // Act
        TaskDto taskDto = taskMapper.toDto(task);

        // Assert
        assertThat(taskDto.id()).isEqualTo(taskId);
        assertThat(taskDto.title()).isEqualTo("Task with Due Date");
        assertThat(taskDto.description()).isEqualTo("Description");
        assertThat(taskDto.dueDate()).isEqualTo(dueDate);
        assertThat(taskDto.status()).isEqualTo(TaskStatus.TODO);
        assertThat(taskDto.priority()).isEqualTo(TaskPriority.HIGH);
    }

    @Test
    void testToDtoWithoutDueDate() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        LocalDateTime now = LocalDateTime.now();

        Task task = new Task();
        task.setId(taskId);
        task.setTitle("Task without Due Date");
        task.setDescription("No due date set");
        task.setDueDate(null);
        task.setStatus(TaskStatus.IN_PROGRESS);
        task.setPriority(TaskPriority.MEDIUM);
        task.setCreated(now);
        task.setUpdated(now);

        // Act
        TaskDto taskDto = taskMapper.toDto(task);

        // Assert
        assertThat(taskDto.id()).isEqualTo(taskId);
        assertThat(taskDto.title()).isEqualTo("Task without Due Date");
        assertThat(taskDto.dueDate()).isNull();
        assertThat(taskDto.status()).isEqualTo(TaskStatus.IN_PROGRESS);
        assertThat(taskDto.priority()).isEqualTo(TaskPriority.MEDIUM);
    }

    @Test
    void testFromDtoWithDueDate() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        LocalDateTime dueDate = LocalDateTime.of(2025, 11, 15, 14, 0);

        TaskDto taskDto = new TaskDto(
            taskId,
            "DTO Task with Due Date",
            "Created from DTO",
            dueDate,
            TaskPriority.LOW,
            TaskStatus.DONE
        );

        // Act
        Task task = taskMapper.fromDto(taskDto);

        // Assert
        assertThat(task.getId()).isEqualTo(taskId);
        assertThat(task.getTitle()).isEqualTo("DTO Task with Due Date");
        assertThat(task.getDescription()).isEqualTo("Created from DTO");
        assertThat(task.getDueDate()).isEqualTo(dueDate);
        assertThat(task.getStatus()).isEqualTo(TaskStatus.DONE);
        assertThat(task.getPriority()).isEqualTo(TaskPriority.LOW);
    }

    @Test
    void testFromDtoWithoutDueDate() {
        // Arrange
        UUID taskId = UUID.randomUUID();

        TaskDto taskDto = new TaskDto(
            taskId,
            "DTO Task without Due Date",
            "No due date in DTO",
            null, // no due date
            TaskPriority.HIGH,
            TaskStatus.TODO
        );

        // Act
        Task task = taskMapper.fromDto(taskDto);

        // Assert
        assertThat(task.getId()).isEqualTo(taskId);
        assertThat(task.getTitle()).isEqualTo("DTO Task without Due Date");
        assertThat(task.getDueDate()).isNull();
        assertThat(task.getStatus()).isEqualTo(TaskStatus.TODO);
        assertThat(task.getPriority()).isEqualTo(TaskPriority.HIGH);
    }

    @Test
    void testRoundTripMappingWithDueDate() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        LocalDateTime dueDate = LocalDateTime.of(2025, 10, 31, 23, 59);

        TaskDto originalDto = new TaskDto(
            taskId,
            "Round Trip Task",
            "Testing round trip mapping",
            dueDate,
            TaskPriority.MEDIUM,
            TaskStatus.IN_PROGRESS
        );

        // Act
        Task task = taskMapper.fromDto(originalDto);
        TaskDto resultDto = taskMapper.toDto(task);

        // Assert
        assertThat(resultDto.id()).isEqualTo(originalDto.id());
        assertThat(resultDto.title()).isEqualTo(originalDto.title());
        assertThat(resultDto.description()).isEqualTo(originalDto.description());
        assertThat(resultDto.dueDate()).isEqualTo(originalDto.dueDate());
        assertThat(resultDto.status()).isEqualTo(originalDto.status());
        assertThat(resultDto.priority()).isEqualTo(originalDto.priority());
    }

    @Test
    void testRoundTripMappingWithoutDueDate() {
        // Arrange
        UUID taskId = UUID.randomUUID();

        TaskDto originalDto = new TaskDto(
            taskId,
            "Round Trip Task No Due Date",
            "Testing round trip mapping without due date",
            null, // no due date
            TaskPriority.LOW,
            TaskStatus.DONE
        );

        // Act
        Task task = taskMapper.fromDto(originalDto);
        TaskDto resultDto = taskMapper.toDto(task);

        // Assert
        assertThat(resultDto.id()).isEqualTo(originalDto.id());
        assertThat(resultDto.title()).isEqualTo(originalDto.title());
        assertThat(resultDto.description()).isEqualTo(originalDto.description());
        assertThat(resultDto.dueDate()).isNull();
        assertThat(resultDto.status()).isEqualTo(originalDto.status());
        assertThat(resultDto.priority()).isEqualTo(originalDto.priority());
    }
}