package com.devtiro.tasks.controllers;

import com.devtiro.tasks.domain.dto.TaskDto;
import com.devtiro.tasks.domain.dto.TaskListDto;
import com.devtiro.tasks.domain.entities.TaskPriority;
import com.devtiro.tasks.domain.entities.TaskStatus;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureWebMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Integration test to verify due date functionality through REST API.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebMvc
@ActiveProfiles("test")
@Transactional
class TaskDueDateIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateTaskWithDueDate() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // First create a task list
        TaskListDto taskListDto = new TaskListDto(
                null, "Holiday Tasks", "Tasks for the holidays", null, null, null
        );

        MvcResult taskListResult = mockMvc.perform(post("/task-lists")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(taskListDto)))
                .andExpect(status().isOk())
                .andReturn();

        TaskListDto createdTaskList = objectMapper.readValue(
                taskListResult.getResponse().getContentAsString(), TaskListDto.class);

        // Now create a task with a due date
        LocalDateTime dueDate = LocalDateTime.of(2025, 12, 25, 10, 30);
        TaskDto taskDto = new TaskDto(
                null,
                "Christmas Shopping",
                "Buy presents for family",
                dueDate,
                TaskPriority.HIGH,
                TaskStatus.TODO
        );

        mockMvc.perform(post("/task-lists/{task_list_id}/tasks", createdTaskList.id())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(taskDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Christmas Shopping"))
                .andExpect(jsonPath("$.description").value("Buy presents for family"))
                .andExpect(jsonPath("$.dueDate").value("2025-12-25T10:30:00"))
                .andExpect(jsonPath("$.priority").value("HIGH"))
                .andExpect(jsonPath("$.status").value("TODO"));
    }

    @Test
    void testCreateTaskWithoutDueDate() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // First create a task list
        TaskListDto taskListDto = new TaskListDto(
                null, "General Tasks", "Tasks without specific deadlines", null, null, null
        );

        MvcResult taskListResult = mockMvc.perform(post("/task-lists")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(taskListDto)))
                .andExpect(status().isOk())
                .andReturn();

        TaskListDto createdTaskList = objectMapper.readValue(
                taskListResult.getResponse().getContentAsString(), TaskListDto.class);

        // Now create a task without a due date
        TaskDto taskDto = new TaskDto(
                null,
                "General Cleanup",
                "Clean up the workspace when time allows",
                null, // no due date
                TaskPriority.LOW,
                TaskStatus.TODO
        );

        mockMvc.perform(post("/task-lists/{task_list_id}/tasks", createdTaskList.id())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(taskDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("General Cleanup"))
                .andExpect(jsonPath("$.description").value("Clean up the workspace when time allows"))
                .andExpect(jsonPath("$.dueDate").doesNotExist())
                .andExpect(jsonPath("$.priority").value("LOW"))
                .andExpect(jsonPath("$.status").value("TODO"));
    }
}