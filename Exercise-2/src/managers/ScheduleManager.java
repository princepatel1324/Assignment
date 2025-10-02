package managers;

import factories.TaskFactory;
import models.Task;
import patterns.behavioral.TaskConflictObserver;
import patterns.structural.TaskStatusDecorator;
import utils.Logger;
import utils.ValidationException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public final class ScheduleManager {
    
    // Creational Design Pattern: Singleton
    private static final ScheduleManager INSTANCE = new ScheduleManager(); // Static instance
    
    private final List<Task> tasks;
    private final TaskFactory taskFactory;
    private final TaskConflictObserver taskConflictObserver; // Behavioral: Observer

    // Private constructor
    private ScheduleManager() { 
        this.tasks = new ArrayList<>();
        this.taskFactory = new TaskFactory();
        this.taskConflictObserver = new TaskConflictObserver();
        Logger.getInstance().log("INFO", "ScheduleManager Singleton initialized.");
    }
    
    // Public static method to get the single instance (Use Case 4)
    public static ScheduleManager getInstance() {
        return INSTANCE;
    }
    
    // Getter for the Observer (used in Program.java for displaying alerts)
    public TaskConflictObserver getTaskConflictObserver() {
        return taskConflictObserver;
    }
    
    // Helper to create and add task (Mandatory Requirement 1)
    public void addTaskFromInput(String description, String start, String end, String priority) throws ValidationException {
        Task newTask = taskFactory.createTask(description, start, end, priority);
        addTask(newTask);
        Logger.getInstance().log("INFO", String.format("Task added: %s", description));
    }

    // Core Add Task logic
    private void addTask(Task newTask) throws ValidationException {
        // Mandatory Requirement 4: Validate that new tasks do not overlap
        if (isConflict(newTask)) {
            String conflictTaskDesc = getConflictingTaskDescription(newTask);
            
            // Behavioral Design Pattern: Observer (Use Case 1)
            taskConflictObserver.update(String.format("Task conflicts with existing task \"%s\".", conflictTaskDesc));
            throw new ValidationException("Task conflicts with existing task \"" + conflictTaskDesc + "\".");
        }
        
        tasks.add(newTask);
        // Optional: Task added successfully. No conflicts.
        taskConflictObserver.update(String.format("Task \"%s\" added successfully. No conflicts.", newTask.getDescription()));
    }
    
    // Mandatory Requirement 2: Remove an existing task
    public void removeTask(String description) throws ValidationException {
        boolean removed = tasks.removeIf(task -> task.getDescription().equalsIgnoreCase(description));
        if (!removed) {
            throw new ValidationException("Task not found.");
        }
        taskConflictObserver.update(String.format("Task \"%s\" removed successfully.", description));
        Logger.getInstance().log("INFO", String.format("Task removed: %s", description));
    }
    
    // Optional Requirement 2: Mark task as completed
    public void markTaskAsCompleted(String description) throws ValidationException {
        Task taskToComplete = tasks.stream()
            .filter(task -> task.getDescription().equalsIgnoreCase(description))
            .findFirst()
            .orElseThrow(() -> new ValidationException("Task not found."));
            
        taskToComplete.markAsCompleted();
        taskConflictObserver.update(String.format("Task \"%s\" marked as completed.", description));
        Logger.getInstance().log("INFO", String.format("Task completed: %s", description));
    }

    // Mandatory Requirement 3: View all tasks sorted by start time
    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled for the day.");
            return;
        }

        // Mandatory Requirement 3: Sort by start time
        List<Task> sortedTasks = tasks.stream()
            .sorted(Task.StartTimeComparator)
            .collect(Collectors.toList());
            
        System.out.println("\n--- Daily Schedule ---");
        for (Task task : sortedTasks) {
            // Structural Design Pattern: Decorator (Use Case 5)
            TaskStatusDecorator decorator = new TaskStatusDecorator(task);
            System.out.println(decorator.displayTaskWithStatus());
        }
    }
    
    // Optional Requirement 3: View tasks for a specific priority level
    public void viewTasksByPriority(String priority) {
         List<Task> filteredTasks = tasks.stream()
            .filter(task -> task.getPriorityLevel().equalsIgnoreCase(priority))
            .sorted(Task.StartTimeComparator)
            .collect(Collectors.toList());
            
        if (filteredTasks.isEmpty()) {
            System.out.println("No tasks scheduled with priority: " + priority);
            return;
        }

        System.out.println("\n--- Tasks with Priority: " + priority + " ---");
        filteredTasks.forEach(task -> {
             TaskStatusDecorator decorator = new TaskStatusDecorator(task);
             System.out.println(decorator.displayTaskWithStatus());
        });
    }

    // Conflict detection helper
    private boolean isConflict(Task newTask) {
        return tasks.stream().anyMatch(existingTask -> existingTask.overlapsWith(newTask));
    }
    
    private String getConflictingTaskDescription(Task newTask) {
        return tasks.stream()
            .filter(existingTask -> existingTask.overlapsWith(newTask))
            .findFirst()
            .map(Task::getDescription)
            .orElse("Unknown Task");
    }
    
    // Behavioral Design Pattern: Command (Used to show the pattern, not fully implemented for a simple console app)
    // Use Case 2: This is where a Command pattern would abstract and execute operations 
    // like AddTaskCommand, RemoveTaskCommand, allowing for an easy Undo/Redo feature.
}