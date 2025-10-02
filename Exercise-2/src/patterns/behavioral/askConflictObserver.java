package patterns.behavioral;

import utils.Logger;

// Behavioral Design Pattern: Observer
public class TaskConflictObserver implements IObserver {
    @Override
    public void update(String message) {
        // Notify the user about task conflicts or updates
        System.out.println(">>> ATTENTION: " + message);
        Logger.getInstance().log("INFO", "Observer notified: " + message);
    }
}