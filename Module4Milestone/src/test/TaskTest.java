//Author: Robert Szabo
//Course: CS 320
//Assignment: Module 4 Milestone
//Date: January 28, 2026

package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import main.Task;

public class TaskTest {

    @Test
    void testTaskCreationSuccess() {
        Task task = new Task("12345", "Module 4 Milestone", "Complete Milestone");
        assertEquals("12345", task.getTaskId());
        assertEquals("Module 4 Milestone", task.getName());
        assertEquals("Complete Milestone", task.getDescription());
    }

    @Test
    void testTaskIdTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("12345678901", "Task", "Description");
        });
    }

    @Test
    void testTaskIdNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task(null, "Task", "Description");
        });
    }

    @Test
    void testNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("12345", "This name is way too long to be valid", "Description");
        });
    }

    @Test
    void testDescriptionTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("12345", "Task", "This description is way too long to be accepted because it exceeds fifty characters.");
        });
    }

    @Test
    void testUpdateNameSuccess() {
        Task task = new Task("12345", "Task", "Description");
        task.setName("Updated Name");
        assertEquals("Updated Name", task.getName());
    }

    @Test
    void testUpdateDescriptionSuccess() {
        Task task = new Task("12345", "Task", "Description");
        task.setDescription("Updated Description");
        assertEquals("Updated Description", task.getDescription());
    }
}
