package patterns.structural;

import models.Task;

// Structural Design Pattern: Decorator
// A simple decorator to add a visual status indicator to the task's output.
public class TaskStatusDecorator {
    private Task task;

    public TaskStatusDecorator(Task task) {
        this.task = task;
    }

    public String displayTaskWithStatus() {
        String status = task.isCompleted() ? " [✅ COMPLETED]" : " [⏳ PENDING]";
        // We rely on Task's toString and append the status
        return task.toString() + status;
    }
}