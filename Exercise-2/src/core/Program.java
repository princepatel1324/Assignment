package core;

import managers.ScheduleManager;
import utils.Logger;
import utils.ValidationException;

import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Logger.getInstance().log("INFO", "Application started.");
        
        // Singleton is ensured by calling getInstance()
        ScheduleManager manager = ScheduleManager.getInstance(); 
        Scanner scanner = new Scanner(System.in);
        
        // Gold standard: Use a state variable instead of while(true)
        boolean isRunning = true; 
        
        while (isRunning) { 
            displayMenu();
            System.out.print("Enter command (or 'exit'): ");
            String input = scanner.nextLine().trim();

            try {
                processCommand(input, manager);
                if (input.equalsIgnoreCase("exit")) {
                    isRunning = false;
                }
            } catch (ValidationException | DateTimeParseException ex) {
                // Mandatory Requirement 5: Appropriate error messages
                manager.getTaskConflictObserver().update("Error: " + ex.getMessage());
                Logger.getInstance().log("WARN", "Validation error: " + ex.getMessage());
            } catch (Exception ex) {
                // Gold Standard: Graceful Exception Handling for unhandled errors
                System.out.println("A critical error occurred. See logs for details.");
                Logger.getInstance().log("FATAL", "Unhandled Exception: " + ex.toString());
            }
        }
        
        Logger.getInstance().log("INFO", "Application shut down.");
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n--- Astronaut Daily Schedule Organizer ---");
        System.out.println("1. ADD <description> <start_time> <end_time> <priority>");
        System.out.println("2. REMOVE <description>");
        System.out.println("3. VIEW");
        System.out.println("4. MARK_COMPLETE <description>");
        System.out.println("5. VIEW_PRIORITY <priority>");
        System.out.println("6. EXIT");
        System.out.println("Example: ADD Morning Exercise 07:00 08:00 High");
    }

    private static void processCommand(String input, ScheduleManager manager) throws Exception {
        String[] parts = input.split(" ", 5);
        String command = parts[0].toUpperCase();

        switch (command) {
            case "ADD":
                if (parts.length != 5) throw new ValidationException("Invalid ADD format. Use: ADD <desc> <start> <end> <priority>");
                manager.addTaskFromInput(parts[1], parts[2], parts[3], parts[4]);
                break;
            case "REMOVE":
                if (parts.length != 2) throw new ValidationException("Invalid REMOVE format. Use: REMOVE <desc>");
                manager.removeTask(parts[1]);
                break;
            case "VIEW":
                manager.viewTasks();
                break;
            case "MARK_COMPLETE": // Optional Requirement 2
                if (parts.length != 2) throw new ValidationException("Invalid MARK_COMPLETE format. Use: MARK_COMPLETE <desc>");
                manager.markTaskAsCompleted(parts[1]);
                break;
            case "VIEW_PRIORITY": // Optional Requirement 3
                if (parts.length != 2) throw new ValidationException("Invalid VIEW_PRIORITY format. Use: VIEW_PRIORITY <priority>");
                manager.viewTasksByPriority(parts[1]);
                break;
            case "EXIT":
                System.out.println("Exiting application...");
                break;
            default:
                System.out.println("Unknown command.");
        }
    }
}