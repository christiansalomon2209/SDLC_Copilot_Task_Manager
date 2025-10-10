package com.devtiro.tasks.domain.entities;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test class for TaskStatus enum to verify the new status values.
 */
class TaskStatusTest {

    @Test
    void testTaskStatusValues() {
        // Verify that the TaskStatus enum has the expected values
        TaskStatus[] expectedValues = {TaskStatus.TODO, TaskStatus.IN_PROGRESS, TaskStatus.DONE};
        TaskStatus[] actualValues = TaskStatus.values();
        
        assertThat(actualValues).hasSize(3);
        assertThat(actualValues).containsExactly(expectedValues);
    }

    @Test
    void testTaskStatusNames() {
        // Verify the string representation of each status
        assertThat(TaskStatus.TODO.name()).isEqualTo("TODO");
        assertThat(TaskStatus.IN_PROGRESS.name()).isEqualTo("IN_PROGRESS");
        assertThat(TaskStatus.DONE.name()).isEqualTo("DONE");
    }

    @Test
    void testTaskStatusValueOf() {
        // Test that we can create enum instances from strings
        assertThat(TaskStatus.valueOf("TODO")).isEqualTo(TaskStatus.TODO);
        assertThat(TaskStatus.valueOf("IN_PROGRESS")).isEqualTo(TaskStatus.IN_PROGRESS);
        assertThat(TaskStatus.valueOf("DONE")).isEqualTo(TaskStatus.DONE);
    }

    @Test
    void testTaskStatusOrdinal() {
        // Test the ordinal values (order of declaration)
        assertThat(TaskStatus.TODO.ordinal()).isEqualTo(0);
        assertThat(TaskStatus.IN_PROGRESS.ordinal()).isEqualTo(1);
        assertThat(TaskStatus.DONE.ordinal()).isEqualTo(2);
    }
}