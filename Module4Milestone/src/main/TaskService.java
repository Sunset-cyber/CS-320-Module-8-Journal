//Author: Robert Szabo
//Course: CS 320
//Assignment: Module 4 Milestone
//Date: January 28, 2026

package main;

import java.util.HashMap;
import java.util.Map;

//adds, deletes, and updates task names and descriptions in a map
public class TaskService {
    private Map<String, Task> tasks = new HashMap<>(); //private map to avoid accidental deletions or overwriting of tasks

    //all changes go through these methods
    public void addTask(Task task) {
        if (tasks.containsKey(task.getTaskId())) {
            throw new IllegalArgumentException("Task ID already exists.");
        }
        tasks.put(task.getTaskId(), task);
    }

    public void deleteTask(String taskId) {
        if (!tasks.containsKey(taskId)) {
            throw new IllegalArgumentException("Task ID not found.");
        }
        tasks.remove(taskId);
    }

    public void updateTaskName(String taskId, String name) {
        Task task = tasks.get(taskId);
        if (task == null) {
            throw new IllegalArgumentException("Task ID not found.");
        }
        task.setName(name);
    }

    public void updateTaskDescription(String taskId, String description) {
        Task task = tasks.get(taskId);
        if (task == null) {
            throw new IllegalArgumentException("Task ID not found.");
        }
        task.setDescription(description);
    }

    // optional helper for testing
    public Task getTask(String taskId) {
        return tasks.get(taskId);
    }
}
