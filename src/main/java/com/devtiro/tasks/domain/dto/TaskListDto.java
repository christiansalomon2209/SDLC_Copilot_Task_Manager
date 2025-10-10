package com.devtiro.tasks.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;
import java.util.UUID;

public record TaskListDto(
        UUID id,
        @NotBlank(message = "Task list title is required")
        @Size(max = 100, message = "Task list title must not exceed 100 characters")
        String title,
        @Size(max = 500, message = "Task list description must not exceed 500 characters")
        String description,
        Integer count,
        Double progress,
        List<TaskDto> tasks
) {
}
