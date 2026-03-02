//Author: Robert Szabo
//Course: CS 320
//Assignment: Module 4 Milestone
//Date: January 28, 2026

package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import main.Task;
import main.TaskService;

public class TaskServiceTest {

    @Test
    void testAddTaskSuccess() {
        TaskService service = new TaskService();
        Task task = new Task("1", "Task One", "Description One");
        service.addTask(task);
        assertEquals(task, service.getTask("1"));
    }

    @Test
    void testAddTaskDuplicateId() {
        TaskService service = new TaskService();
        Task task1 = new Task("1", "Task One", "Description One");
        Task task2 = new Task("1", "Task Two", "Description Two");
        service.addTask(task1);
        assertThrows(IllegalArgumentException.class, () -> {
            service.addTask(task2);
        });
    }

    @Test
    void testDeleteTaskSuccess() {
        TaskService service = new TaskService();
        Task task = new Task("1", "Task One", "Description One");
        service.addTask(task);
        service.deleteTask("1");
        assertNull(service.getTask("1"));
    }

    @Test
    void testDeleteTaskNotFound() {
        TaskService service = new TaskService();
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteTask("999");
        });
    }

    @Test
    void testUpdateTaskNameSuccess() {
        TaskService service = new TaskService();
        Task task = new Task("1", "Old Name", "Description");
        service.addTask(task);
        service.updateTaskName("1", "New Name");
        assertEquals("New Name", service.getTask("1").getName());
    }

    @Test
    void testUpdateTaskDescriptionSuccess() {
        TaskService service = new TaskService();
        Task task = new Task("1", "Name", "Old Description");
        service.addTask(task);
        service.updateTaskDescription("1", "New Description");
        assertEquals("New Description", service.getTask("1").getDescription());
    }

    @Test
    void testUpdateTaskNotFound() {
        TaskService service = new TaskService();
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateTaskName("999", "Name");
        });
    }
}
