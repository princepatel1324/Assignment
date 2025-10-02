package factories;

import models.Task;
import utils.ValidationException;

import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class TaskFactory {

    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    // Creational Design Pattern: Factory
    public Task createTask(String description, String startTimeStr, String endTimeStr, String priorityLevel) throws ValidationException {
        try {
            // Validate priority
            if (!isValidPriority(priorityLevel)) {
                throw new ValidationException("Invalid priority level. Must be High, Medium, or Low.");
            }

            // Validate and parse time (Assuming tasks are for today's date for simplicity)
            LocalTime startTime = LocalTime.parse(startTimeStr, TIME_FORMATTER);
            LocalTime endTime = LocalTime.parse(endTimeStr, TIME_FORMATTER);
            
            if (startTime.isAfter(endTime) || startTime.equals(endTime)) {
                throw new ValidationException("Start time must be before end time.");
            }

            // Create a Task object (today's date + time)
            LocalDateTime startDateTime = LocalDateTime.now().with(startTime);
            LocalDateTime endDateTime = LocalDateTime.now().with(endTime);
            
            // Use different constructors/subclasses here for a more advanced Factory (Use Case 3)
            // For simplicity, we use one Task class now.
            return new Task(description, startDateTime, endDateTime, priorityLevel);
            
        } catch (DateTimeParseException ex) {
            throw new ValidationException("Invalid time format. Use HH:mm (e.g., 07:00).");
        }
    }
    
    private boolean isValidPriority(String priority) {
        return priority.equalsIgnoreCase("High") || priority.equalsIgnoreCase("Medium") || priority.equalsIgnoreCase("Low");
    }
}