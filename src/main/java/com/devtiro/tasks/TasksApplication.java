package com.devtiro.tasks;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Tasks Spring Boot application.
 */
@SpringBootApplication // Marks this class as a Spring Boot application
public class TasksApplication {

    /**
     * Application main method. Starts the Spring Boot application.
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(TasksApplication.class, args); // Launches the application
    }

}
