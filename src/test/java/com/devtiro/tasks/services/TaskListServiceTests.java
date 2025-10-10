package com.devtiro.tasks.services;

import com.devtiro.tasks.domain.entities.TaskList;
import com.devtiro.tasks.services.impl.TaskListServiceImpl;
import com.devtiro.tasks.repositories.TaskListRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for TaskListServiceImpl.
 * These tests verify the business logic of the task list service layer.
 */
@ExtendWith(MockitoExtension.class)
class TaskListServiceTests {

    @Mock
    private TaskListRepository taskListRepository;

    @InjectMocks
    private TaskListServiceImpl taskListService;

    private TaskList sampleTaskList;
    private UUID sampleId;

    @BeforeEach
    void setUp() {
        sampleId = UUID.randomUUID();
        sampleTaskList = new TaskList();
        sampleTaskList.setId(sampleId);
        sampleTaskList.setTitle("Sample Task List");
        sampleTaskList.setDescription("Sample Description");
    }

    /**
     * Test listing all task lists.
     */
    @Test
    void testListTaskLists() {
        // Arrange
        TaskList taskList1 = new TaskList();
        taskList1.setTitle("Work Tasks");
        TaskList taskList2 = new TaskList();
        taskList2.setTitle("Personal Tasks");
        
        List<TaskList> mockTaskLists = Arrays.asList(taskList1, taskList2);
        when(taskListRepository.findAll()).thenReturn(mockTaskLists);

        // Act
        List<TaskList> result = taskListService.listTaskLists();

        // Assert
        assertThat(result).hasSize(2);
        assertThat(result.get(0).getTitle()).isEqualTo("Work Tasks");
        assertThat(result.get(1).getTitle()).isEqualTo("Personal Tasks");
        verify(taskListRepository, times(1)).findAll();
    }

    /**
     * Test creating a new task list.
     */
    @Test
    void testCreateTaskList() {
        // Arrange
        TaskList newTaskList = new TaskList();
        newTaskList.setTitle("New Task List");
        newTaskList.setDescription("New Description");

        when(taskListRepository.save(any(TaskList.class))).thenReturn(sampleTaskList);

        // Act
        TaskList result = taskListService.createTaskList(newTaskList);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(sampleId);
        assertThat(result.getTitle()).isEqualTo("Sample Task List");
        verify(taskListRepository, times(1)).save(any(TaskList.class));
    }

    /**
     * Test getting a task list by ID.
     */
    @Test
    void testGetTaskList() {
        // Arrange
        when(taskListRepository.findById(sampleId)).thenReturn(Optional.of(sampleTaskList));

        // Act
        Optional<TaskList> result = taskListService.getTaskList(sampleId);

        // Assert
        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(sampleId);
        assertThat(result.get().getTitle()).isEqualTo("Sample Task List");
        verify(taskListRepository, times(1)).findById(sampleId);
    }

    /**
     * Test getting a non-existent task list.
     */
    @Test
    void testGetTaskListNotFound() {
        // Arrange
        UUID nonExistentId = UUID.randomUUID();
        when(taskListRepository.findById(nonExistentId)).thenReturn(Optional.empty());

        // Act
        Optional<TaskList> result = taskListService.getTaskList(nonExistentId);

        // Assert
        assertThat(result).isEmpty();
        verify(taskListRepository, times(1)).findById(nonExistentId);
    }

    /**
     * Test updating a task list.
     */
    @Test
    void testUpdateTaskList() {
        // Arrange
        TaskList updatedTaskList = new TaskList();
        updatedTaskList.setId(sampleId); // Set the ID for update
        updatedTaskList.setTitle("Updated Title");
        updatedTaskList.setDescription("Updated Description");

        when(taskListRepository.findById(sampleId)).thenReturn(Optional.of(sampleTaskList));
        when(taskListRepository.save(any(TaskList.class))).thenReturn(sampleTaskList);

        // Act
        TaskList result = taskListService.updateTaskList(sampleId, updatedTaskList);

        // Assert
        assertThat(result).isNotNull();
        verify(taskListRepository, times(1)).findById(sampleId);
        verify(taskListRepository, times(1)).save(any(TaskList.class));
    }

    /**
     * Test deleting a task list.
     */
    @Test
    void testDeleteTaskList() {
        // Arrange
        doNothing().when(taskListRepository).deleteById(sampleId);

        // Act
        taskListService.deleteTaskList(sampleId);

        // Assert
        verify(taskListRepository, times(1)).deleteById(sampleId);
    }

    /**
     * Test that repository is called correctly for all operations.
     */
    @Test
    void testRepositoryInteractions() {
        // Test that service layer properly delegates to repository
        when(taskListRepository.findAll()).thenReturn(Arrays.asList(sampleTaskList));
        
        List<TaskList> taskLists = taskListService.listTaskLists();
        
        assertThat(taskLists).isNotEmpty();
        verify(taskListRepository).findAll();
        verifyNoMoreInteractions(taskListRepository);
    }

    /**
     * Test error handling when creating a task list with an existing ID.
     */
    @Test
    void testCreateTaskListWithExistingId() {
        // Arrange
        TaskList taskListWithId = new TaskList();
        taskListWithId.setId(UUID.randomUUID());
        taskListWithId.setTitle("Task List");

        // Act & Assert
        try {
            taskListService.createTaskList(taskListWithId);
        } catch (IllegalArgumentException e) {
            assertThat(e.getMessage()).isEqualTo("Task list already has an ID!");
        }
        
        verify(taskListRepository, never()).save(any(TaskList.class));
    }

    /**
     * Test error handling when updating with mismatched IDs.
     */
    @Test
    void testUpdateTaskListWithMismatchedIds() {
        // Arrange
        UUID differentId = UUID.randomUUID();
        TaskList updatedTaskList = new TaskList();
        updatedTaskList.setId(differentId);
        updatedTaskList.setTitle("Updated Title");

        // Act & Assert
        try {
            taskListService.updateTaskList(sampleId, updatedTaskList);
        } catch (IllegalArgumentException e) {
            assertThat(e.getMessage()).isEqualTo("Attempting to change task list ID, this is not permitted!");
        }
        
        verify(taskListRepository, never()).save(any(TaskList.class));
    }
}