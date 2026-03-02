//Author: Robert Szabo
//Course: CS 320
//Assignment: Module 4 Milestone
//Date: January 28, 2026

package main;

public class Task {
	private final String taskId; //initiate variables
    private String name;
    private String description;

    public Task(String taskId, String name, String description) { //use decision branching and exception handling to identify errors
        if (taskId == null || taskId.length() > 10) {
            throw new IllegalArgumentException("Task ID must not be null and must be 10 characters or less.");
        }
        if (name == null || name.length() > 20) {
            throw new IllegalArgumentException("Name must not be null and must be 20 characters or less.");
        }
        if (description == null || description.length() > 50) {
            throw new IllegalArgumentException("Description must not be null and must be 50 characters or less.");
        }

        this.taskId = taskId;
        this.name = name;
        this.description = description;
    }

//getters   
    public String getTaskId() {
        return taskId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
    
//setters
    public void setName(String name) {
        if (name == null || name.length() > 20) {
            throw new IllegalArgumentException("Name must not be null and must be 20 characters or less.");
        }
        this.name = name;
    }

    public void setDescription(String description) {
        if (description == null || description.length() > 50) {
            throw new IllegalArgumentException("Description must not be null and must be 50 characters or less.");
        }
        this.description = description;
    }
}
