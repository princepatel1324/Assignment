package utils;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

// Gold Standard: Logging (Implemented as a Singleton)
public class SimpleLogger {
    private static SimpleLogger instance;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    private SimpleLogger() {}

    public static SimpleLogger getInstance() {
        if (instance == null) {
            instance = new SimpleLogger();
        }
        return instance;
    }

    public void log(String message) {
        System.out.println("[" + LocalTime.now().format(FORMATTER) + "] INFO: " + message);
    }
}