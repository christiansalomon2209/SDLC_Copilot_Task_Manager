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

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Integration test to verify character limit validation through REST API.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebMvc
@ActiveProfiles("test")
@Transactional
class CharacterLimitIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateTaskListWithTitleExceedingLimit() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // Create a task list with title exceeding 100 characters
        String longTitle = "a".repeat(101);
        TaskListDto taskListDto = new TaskListDto(
                null, longTitle, "Valid description", null, null, null
        );

        mockMvc.perform(post("/task-lists")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(taskListDto)))
                .andExpect(status().is4xxClientError()); // Should return 400 Bad Request
    }

    @Test
    void testCreateTaskListWithDescriptionExceedingLimit() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // Create a task list with description exceeding 500 characters
        String longDescription = "a".repeat(501);
        TaskListDto taskListDto = new TaskListDto(
                null, "Valid Title", longDescription, null, null, null
        );

        mockMvc.perform(post("/task-lists")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(taskListDto)))
                .andExpect(status().is4xxClientError()); // Should return 400 Bad Request
    }

    @Test
    void testCreateTaskWithTitleExceedingLimit() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // First create a valid task list
        TaskListDto taskListDto = new TaskListDto(
                null, "Valid Task List", "Description", null, null, null
        );

        MvcResult taskListResult = mockMvc.perform(post("/task-lists")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(taskListDto)))
                .andExpect(status().isOk())
                .andReturn();

        TaskListDto createdTaskList = objectMapper.readValue(
                taskListResult.getResponse().getContentAsString(), TaskListDto.class);

        // Now create a task with title exceeding 100 characters
        String longTitle = "a".repeat(101);
        TaskDto taskDto = new TaskDto(
                null, longTitle, "Valid description", null, TaskPriority.MEDIUM, TaskStatus.TODO
        );

        mockMvc.perform(post("/task-lists/{task_list_id}/tasks", createdTaskList.id())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(taskDto)))
                .andExpect(status().is4xxClientError()); // Should return 400 Bad Request
    }

    @Test
    void testCreateTaskWithDescriptionExceedingLimit() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // First create a valid task list
        TaskListDto taskListDto = new TaskListDto(
                null, "Valid Task List", "Description", null, null, null
        );

        MvcResult taskListResult = mockMvc.perform(post("/task-lists")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(taskListDto)))
                .andExpect(status().isOk())
                .andReturn();

        TaskListDto createdTaskList = objectMapper.readValue(
                taskListResult.getResponse().getContentAsString(), TaskListDto.class);

        // Now create a task with description exceeding 500 characters
        String longDescription = "a".repeat(501);
        TaskDto taskDto = new TaskDto(
                null, "Valid Title", longDescription, null, TaskPriority.MEDIUM, TaskStatus.TODO
        );

        mockMvc.perform(post("/task-lists/{task_list_id}/tasks", createdTaskList.id())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(taskDto)))
                .andExpect(status().is4xxClientError()); // Should return 400 Bad Request
    }

    @Test
    void testCreateTaskListWithValidLengths() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // Create a task list with exactly 100 character title and 500 character description
        String exactTitle = "a".repeat(100);
        String exactDescription = "b".repeat(500);
        TaskListDto taskListDto = new TaskListDto(
                null, exactTitle, exactDescription, null, null, null
        );

        mockMvc.perform(post("/task-lists")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(taskListDto)))
                .andExpect(status().isOk()); // Should succeed
    }

    @Test
    void testCreateTaskWithValidLengths() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // First create a valid task list
        TaskListDto taskListDto = new TaskListDto(
                null, "Valid Task List", "Description", null, null, null
        );

        MvcResult taskListResult = mockMvc.perform(post("/task-lists")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(taskListDto)))
                .andExpect(status().isOk())
                .andReturn();

        TaskListDto createdTaskList = objectMapper.readValue(
                taskListResult.getResponse().getContentAsString(), TaskListDto.class);

        // Now create a task with exactly 100 character title and 500 character description
        String exactTitle = "c".repeat(100);
        String exactDescription = "d".repeat(500);
        TaskDto taskDto = new TaskDto(
                null, exactTitle, exactDescription, null, TaskPriority.HIGH, TaskStatus.TODO
        );

        mockMvc.perform(post("/task-lists/{task_list_id}/tasks", createdTaskList.id())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(taskDto)))
                .andExpect(status().isOk()); // Should succeed
    }
}