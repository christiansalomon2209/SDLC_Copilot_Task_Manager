package com.devtiro.tasks.domain.entities;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test class for Task entity to verify due date functionality.
 */
class TaskDueDateTest {

    @Test
    void testTaskWithDueDate() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        LocalDateTime dueDate = LocalDateTime.of(2025, 12, 25, 10, 30);
        
        Task task = new Task();
        task.setId(taskId);
        task.setTitle("Task with Due Date");
        task.setDescription("This task has a specific due date");
        task.setDueDate(dueDate);
        task.setStatus(TaskStatus.TODO);
        task.setPriority(TaskPriority.HIGH);

        // Act & Assert
        assertThat(task.getDueDate()).isEqualTo(dueDate);
        assertThat(task.getDueDate()).isNotNull();
    }

    @Test
    void testTaskWithoutDueDate() {
        // Arrange
        Task task = new Task();
        task.setTitle("Task without Due Date");
        task.setDescription("This task has no specific due date");
        task.setStatus(TaskStatus.TODO);
        task.setPriority(TaskPriority.MEDIUM);

        // Act & Assert
        assertThat(task.getDueDate()).isNull();
    }

    @Test
    void testTaskConstructorWithDueDate() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        LocalDateTime dueDate = LocalDateTime.of(2025, 11, 15, 14, 0);
        LocalDateTime now = LocalDateTime.now();

        // Act
        Task task = new Task(
            taskId,
            "Constructor Task",
            "Task created via constructor",
            dueDate,
            TaskStatus.IN_PROGRESS,
            TaskPriority.LOW,
            null, // taskList
            now,  // created
            now   // updated
        );

        // Assert
        assertThat(task.getDueDate()).isEqualTo(dueDate);
        assertThat(task.getTitle()).isEqualTo("Constructor Task");
        assertThat(task.getStatus()).isEqualTo(TaskStatus.IN_PROGRESS);
        assertThat(task.getPriority()).isEqualTo(TaskPriority.LOW);
    }

    @Test
    void testTaskConstructorWithoutDueDate() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        LocalDateTime now = LocalDateTime.now();

        // Act
        Task task = new Task(
            taskId,
            "Constructor Task No Due Date",
            "Task created via constructor without due date",
            null, // no due date
            TaskStatus.TODO,
            TaskPriority.MEDIUM,
            null, // taskList
            now,  // created
            now   // updated
        );

        // Assert
        assertThat(task.getDueDate()).isNull();
        assertThat(task.getTitle()).isEqualTo("Constructor Task No Due Date");
        assertThat(task.getStatus()).isEqualTo(TaskStatus.TODO);
    }

    @Test
    void testTaskEqualityWithDueDate() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        LocalDateTime dueDate = LocalDateTime.of(2025, 10, 31, 23, 59);
        LocalDateTime now = LocalDateTime.now();

        Task task1 = new Task(taskId, "Equal Task", "Description", dueDate, 
                             TaskStatus.TODO, TaskPriority.HIGH, null, now, now);
        Task task2 = new Task(taskId, "Equal Task", "Description", dueDate, 
                             TaskStatus.TODO, TaskPriority.HIGH, null, now, now);

        // Act & Assert
        assertThat(task1).isEqualTo(task2);
        assertThat(task1.hashCode()).isEqualTo(task2.hashCode());
    }

    @Test
    void testTaskInequalityWithDifferentDueDates() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        LocalDateTime dueDate1 = LocalDateTime.of(2025, 10, 31, 23, 59);
        LocalDateTime dueDate2 = LocalDateTime.of(2025, 11, 1, 0, 0);
        LocalDateTime now = LocalDateTime.now();

        Task task1 = new Task(taskId, "Task", "Description", dueDate1, 
                             TaskStatus.TODO, TaskPriority.HIGH, null, now, now);
        Task task2 = new Task(taskId, "Task", "Description", dueDate2, 
                             TaskStatus.TODO, TaskPriority.HIGH, null, now, now);

        // Act & Assert
        assertThat(task1).isNotEqualTo(task2);
    }

    @Test
    void testTaskToStringIncludesDueDate() {
        // Arrange
        LocalDateTime dueDate = LocalDateTime.of(2025, 12, 31, 12, 0);
        Task task = new Task();
        task.setTitle("Year End Task");
        task.setDueDate(dueDate);
        task.setStatus(TaskStatus.TODO);
        task.setPriority(TaskPriority.HIGH);

        // Act
        String taskString = task.toString();

        // Assert
        assertThat(taskString).contains("dueDate=" + dueDate);
        assertThat(taskString).contains("Year End Task");
    }
}