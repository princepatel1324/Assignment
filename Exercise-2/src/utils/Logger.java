package utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Simulates a simple Logger adapted for our application needs
public class Logger {
    private static Logger instance = new Logger();
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private Logger() {
        // Private constructor for the Singleton aspect of logging utility
    }

    public static Logger getInstance() {
        return instance;
    }

    // Gold Standard: Logging Mechanism
    public void log(String level, String message) {
        // In a real application, this would write to a file or remote service.
        String logEntry = String.format("[%s] [%s]: %s", 
            LocalDateTime.now().format(FORMATTER), 
            level.toUpperCase(), 
            message);
        
        // For console app, we just print to standard error for FATAL/ERROR, and standard out for others.
        if (level.equalsIgnoreCase("FATAL") || level.equalsIgnoreCase("ERROR")) {
            System.err.println(logEntry);
        } else {
            // System.out.println(logEntry); // Commented out to reduce menu clutter
        }
    }
}