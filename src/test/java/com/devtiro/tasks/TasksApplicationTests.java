package com.devtiro.tasks;

import com.devtiro.tasks.controllers.TaskListController;
import com.devtiro.tasks.controllers.TasksController;
import com.devtiro.tasks.repositories.TaskListRepository;
import com.devtiro.tasks.repositories.TaskRepository;
import com.devtiro.tasks.services.TaskListService;
import com.devtiro.tasks.services.TaskService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Comprehensive test class to verify that the Spring application context loads successfully
 * and all essential beans are properly configured.
 */
@SpringBootTest // Boots up the Spring context for testing
@ActiveProfiles("test") // Use test profile for configuration
class TasksApplicationTests {

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private TaskListController taskListController;

    @Autowired
    private TasksController tasksController;

    @Autowired
    private TaskListService taskListService;

    @Autowired
    private TaskService taskService;

    @Autowired
    private TaskListRepository taskListRepository;

    @Autowired
    private TaskRepository taskRepository;

    /**
     * Test to ensure the application context loads without errors.
     */
    @Test
    void contextLoads() {
        // This test will fail if the Spring context cannot be loaded
        assertThat(applicationContext).isNotNull();
    }

    /**
     * Test to verify that all essential controllers are loaded and autowired correctly.
     */
    @Test
    void controllersAreLoaded() {
        assertThat(taskListController).isNotNull();
        assertThat(tasksController).isNotNull();
    }

    /**
     * Test to verify that all service layer beans are loaded and autowired correctly.
     */
    @Test
    void servicesAreLoaded() {
        assertThat(taskListService).isNotNull();
        assertThat(taskService).isNotNull();
    }

    /**
     * Test to verify that all repository layer beans are loaded and autowired correctly.
     */
    @Test
    void repositoriesAreLoaded() {
        assertThat(taskListRepository).isNotNull();
        assertThat(taskRepository).isNotNull();
    }

    /**
     * Test to verify that the main application class exists and can be instantiated.
     */
    @Test
    void mainApplicationClassExists() {
        assertThat(TasksApplication.class).isNotNull();
        
        // Verify the class has the required main method
        try {
            TasksApplication.class.getDeclaredMethod("main", String[].class);
        } catch (NoSuchMethodException e) {
            throw new AssertionError("TasksApplication should have a main method", e);
        }
    }

    /**
     * Test to verify that essential Spring Boot annotations are present.
     */
    @Test
    void springBootAnnotationsArePresent() {
        assertThat(TasksApplication.class.isAnnotationPresent(
            org.springframework.boot.autoconfigure.SpringBootApplication.class))
            .isTrue();
    }

    /**
     * Test to verify that the application context contains the expected number of beans.
     * This helps catch configuration issues where beans might not be loaded.
     */
    @Test
    void applicationContextContainsExpectedBeans() {
        String[] beanNames = applicationContext.getBeanDefinitionNames();
        
        // Verify we have a reasonable number of beans loaded
        // (Spring Boot typically loads many beans)
        assertThat(beanNames.length).isGreaterThan(50);
        
        // Verify specific custom beans are present
        assertThat(applicationContext.containsBean("taskListController")).isTrue();
        assertThat(applicationContext.containsBean("tasksController")).isTrue();
    }

    /**
     * Test to verify that the H2 test database configuration is working.
     */
    @Test
    void testDatabaseConfigurationIsWorking() {
        // The repositories should be functional if the database is configured correctly
        assertThat(taskListRepository.findAll()).isNotNull();
        assertThat(taskRepository.findAll()).isNotNull();
    }

}
