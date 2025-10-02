package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;

public class Task {
    private String description;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String priorityLevel;
    private boolean isCompleted;

    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    public Task(String description, LocalDateTime startTime, LocalDateTime endTime, String priorityLevel) {
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
        this.priorityLevel = priorityLevel;
        this.isCompleted = false;
    }

    // Getters
    public String getDescription() { return description; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public String getPriorityLevel() { return priorityLevel; }
    public boolean isCompleted() { return isCompleted; }

    // Setter (for Optional Requirement 2)
    public void markAsCompleted() { this.isCompleted = true; }

    // Mandatory Requirement 4: Validation logic
    public boolean overlapsWith(Task other) {
        // Overlap: (StartA < EndB) and (EndA > StartB)
        return this.startTime.isBefore(other.endTime) && this.endTime.isAfter(other.startTime);
    }
    
    // For sorting (Mandatory Requirement 3)
    public static Comparator<Task> StartTimeComparator = Comparator.comparing(Task::getStartTime);

    @Override
    public String toString() {
        String status = isCompleted ? "[COMPLETED]" : "";
        return String.format("%s-%s: %s [%s] %s", 
            startTime.format(TIME_FORMATTER), 
            endTime.format(TIME_FORMATTER), 
            description, 
            priorityLevel,
            status).trim();
    }
}