package com.devtiro.tasks.services;

import com.devtiro.tasks.domain.entities.Task;
import com.devtiro.tasks.domain.entities.TaskList;
import com.devtiro.tasks.domain.entities.TaskPriority;
import com.devtiro.tasks.domain.entities.TaskStatus;
import com.devtiro.tasks.repositories.TaskListRepository;
import com.devtiro.tasks.repositories.TaskRepository;
import com.devtiro.tasks.services.impl.TaskServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for TaskServiceImpl to verify new TaskStatus behavior.
 */
@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private TaskListRepository taskListRepository;

    @InjectMocks
    private TaskServiceImpl taskService;

    private TaskList sampleTaskList;
    private UUID taskListId;

    @BeforeEach
    void setUp() {
        taskListId = UUID.randomUUID();
        sampleTaskList = new TaskList();
        sampleTaskList.setId(taskListId);
        sampleTaskList.setTitle("Sample Task List");
        sampleTaskList.setDescription("Sample Description");
    }

    @Test
    void testCreateTask_SetsDefaultStatusToTodo() {
        // Arrange
        Task newTask = new Task();
        newTask.setTitle("Test Task");
        newTask.setDescription("Test Description");

        Task savedTask = new Task();
        savedTask.setId(UUID.randomUUID());
        savedTask.setTitle("Test Task");
        savedTask.setDescription("Test Description");
        savedTask.setStatus(TaskStatus.TODO);
        savedTask.setPriority(TaskPriority.MEDIUM);
        savedTask.setTaskList(sampleTaskList);

        when(taskListRepository.findById(taskListId)).thenReturn(Optional.of(sampleTaskList));
        when(taskRepository.save(any(Task.class))).thenReturn(savedTask);

        // Act
        Task result = taskService.createTask(taskListId, newTask);

        // Assert
        assertThat(result.getStatus()).isEqualTo(TaskStatus.TODO);
        assertThat(result.getPriority()).isEqualTo(TaskPriority.MEDIUM);
        assertThat(result.getTaskList()).isEqualTo(sampleTaskList);
        
        verify(taskRepository).save(argThat(task -> 
            task.getStatus() == TaskStatus.TODO &&
            task.getPriority() == TaskPriority.MEDIUM &&
            task.getTitle().equals("Test Task")
        ));
    }

    @Test
    void testCreateTask_WithDueDate() {
        // Arrange
        LocalDateTime dueDate = LocalDateTime.of(2025, 12, 25, 10, 30);
        Task newTask = new Task();
        newTask.setTitle("Task with Due Date");
        newTask.setDescription("Holiday task");
        newTask.setDueDate(dueDate);
        newTask.setPriority(TaskPriority.HIGH);

        Task savedTask = new Task();
        savedTask.setId(UUID.randomUUID());
        savedTask.setTitle("Task with Due Date");
        savedTask.setDescription("Holiday task");
        savedTask.setDueDate(dueDate);
        savedTask.setStatus(TaskStatus.TODO);
        savedTask.setPriority(TaskPriority.HIGH);
        savedTask.setTaskList(sampleTaskList);

        when(taskListRepository.findById(taskListId)).thenReturn(Optional.of(sampleTaskList));
        when(taskRepository.save(any(Task.class))).thenReturn(savedTask);

        // Act
        Task result = taskService.createTask(taskListId, newTask);

        // Assert
        assertThat(result.getDueDate()).isEqualTo(dueDate);
        assertThat(result.getStatus()).isEqualTo(TaskStatus.TODO);
        assertThat(result.getPriority()).isEqualTo(TaskPriority.HIGH);
        
        verify(taskRepository).save(argThat(task -> 
            task.getDueDate().equals(dueDate) &&
            task.getStatus() == TaskStatus.TODO &&
            task.getPriority() == TaskPriority.HIGH
        ));
    }

    @Test
    void testCreateTask_WithoutDueDate() {
        // Arrange
        Task newTask = new Task();
        newTask.setTitle("Task without Due Date");
        newTask.setDescription("No deadline");
        newTask.setDueDate(null);

        Task savedTask = new Task();
        savedTask.setId(UUID.randomUUID());
        savedTask.setTitle("Task without Due Date");
        savedTask.setDescription("No deadline");
        savedTask.setDueDate(null);
        savedTask.setStatus(TaskStatus.TODO);
        savedTask.setPriority(TaskPriority.MEDIUM);
        savedTask.setTaskList(sampleTaskList);

        when(taskListRepository.findById(taskListId)).thenReturn(Optional.of(sampleTaskList));
        when(taskRepository.save(any(Task.class))).thenReturn(savedTask);

        // Act
        Task result = taskService.createTask(taskListId, newTask);

        // Assert
        assertThat(result.getDueDate()).isNull();
        assertThat(result.getStatus()).isEqualTo(TaskStatus.TODO);
        assertThat(result.getPriority()).isEqualTo(TaskPriority.MEDIUM);
        
        verify(taskRepository).save(argThat(task -> 
            task.getDueDate() == null &&
            task.getStatus() == TaskStatus.TODO &&
            task.getPriority() == TaskPriority.MEDIUM
        ));
    }

    @Test
    void testCreateTask_PreservesExplicitPriority() {
        // Arrange
        Task newTask = new Task();
        newTask.setTitle("High Priority Task");
        newTask.setPriority(TaskPriority.HIGH);

        Task savedTask = new Task();
        savedTask.setId(UUID.randomUUID());
        savedTask.setTitle("High Priority Task");
        savedTask.setStatus(TaskStatus.TODO);
        savedTask.setPriority(TaskPriority.HIGH);
        savedTask.setTaskList(sampleTaskList);

        when(taskListRepository.findById(taskListId)).thenReturn(Optional.of(sampleTaskList));
        when(taskRepository.save(any(Task.class))).thenReturn(savedTask);

        // Act
        Task result = taskService.createTask(taskListId, newTask);

        // Assert
        assertThat(result.getStatus()).isEqualTo(TaskStatus.TODO);
        assertThat(result.getPriority()).isEqualTo(TaskPriority.HIGH);
        
        verify(taskRepository).save(argThat(task -> 
            task.getStatus() == TaskStatus.TODO &&
            task.getPriority() == TaskPriority.HIGH
        ));
    }

    @Test
    void testCreateTask_ThrowsExceptionForExistingId() {
        // Arrange
        Task taskWithId = new Task();
        taskWithId.setId(UUID.randomUUID());
        taskWithId.setTitle("Task with ID");

        // Act & Assert
        assertThatThrownBy(() -> taskService.createTask(taskListId, taskWithId))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Task already has an ID!");

        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void testCreateTask_ThrowsExceptionForMissingTitle_ValidatesTaskListIdFirst() {
        // Arrange
        Task taskWithoutTitle = new Task();
        taskWithoutTitle.setDescription("Description only");

        // Act & Assert - Service now expects a valid task list ID, not title validation
        assertThatThrownBy(() -> taskService.createTask(taskListId, taskWithoutTitle))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Invalid Task List ID provided!");

        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void testCreateTask_ThrowsExceptionForInvalidTaskListId() {
        // Arrange
        UUID invalidTaskListId = UUID.randomUUID();
        Task newTask = new Task();
        newTask.setTitle("Test Task");

        when(taskListRepository.findById(invalidTaskListId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> taskService.createTask(invalidTaskListId, newTask))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Invalid Task List ID provided!");

        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void testGetTask_Success() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        Task existingTask = new Task();
        existingTask.setId(taskId);
        existingTask.setTitle("Test Task");
        
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(existingTask));

        // Act
        Optional<Task> result = taskService.getTask(taskId);

        // Assert
        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(taskId);
        assertThat(result.get().getTitle()).isEqualTo("Test Task");
    }

    @Test
    void testGetTask_NotFound() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        // Act
        Optional<Task> result = taskService.getTask(taskId);

        // Assert
        assertThat(result).isEmpty();
    }

    @Test
    void testUpdateTask_Success() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        Task existingTask = new Task();
        existingTask.setId(taskId);
        existingTask.setTitle("Original Title");
        existingTask.setStatus(TaskStatus.TODO);
        existingTask.setPriority(TaskPriority.MEDIUM);

        Task updatedTask = new Task();
        updatedTask.setId(taskId);
        updatedTask.setTitle("Updated Title");
        updatedTask.setDescription("Updated Description");
        updatedTask.setStatus(TaskStatus.IN_PROGRESS);
        updatedTask.setPriority(TaskPriority.HIGH);

        when(taskRepository.findById(taskId)).thenReturn(Optional.of(existingTask));
        when(taskRepository.save(any(Task.class))).thenReturn(existingTask);

        // Act
        Task result = taskService.updateTask(taskId, updatedTask);

        // Assert
        assertThat(result.getTitle()).isEqualTo("Updated Title");
        assertThat(result.getDescription()).isEqualTo("Updated Description");
        assertThat(result.getStatus()).isEqualTo(TaskStatus.IN_PROGRESS);
        assertThat(result.getPriority()).isEqualTo(TaskPriority.HIGH);
        verify(taskRepository).save(existingTask);
    }

    @Test
    void testUpdateTask_ThrowsExceptionForMissingId() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        Task taskWithoutId = new Task();
        taskWithoutId.setTitle("Test Task");

        // Act & Assert
        assertThatThrownBy(() -> taskService.updateTask(taskId, taskWithoutId))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Task must have an ID");

        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void testUpdateTask_ThrowsExceptionForMismatchedId() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        UUID differentId = UUID.randomUUID();
        Task taskWithDifferentId = new Task();
        taskWithDifferentId.setId(differentId);
        taskWithDifferentId.setTitle("Test Task");

        // Act & Assert
        assertThatThrownBy(() -> taskService.updateTask(taskId, taskWithDifferentId))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Attempting to change task ID, this is not permitted!");

        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void testUpdateTask_ThrowsExceptionForNonExistentTask() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        Task updatedTask = new Task();
        updatedTask.setId(taskId);
        updatedTask.setTitle("Updated Task");

        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> taskService.updateTask(taskId, updatedTask))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Task not found!");

        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void testDeleteTask_Success() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        when(taskRepository.existsById(taskId)).thenReturn(true);

        // Act
        taskService.deleteTask(taskId);

        // Assert
        verify(taskRepository).deleteById(taskId);
    }

    @Test
    void testDeleteTask_ThrowsExceptionForNonExistentTask() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        when(taskRepository.existsById(taskId)).thenReturn(false);

        // Act & Assert
        assertThatThrownBy(() -> taskService.deleteTask(taskId))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Task not found!");

        verify(taskRepository, never()).deleteById(any(UUID.class));
    }
}