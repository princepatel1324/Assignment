package behavioral.observer;

import utils.SimpleLogger;
import java.util.ArrayList;
import java.util.List;

public class Stock {
    private final String name;
    private double price;
    private final List<Trader> traders = new ArrayList<>();
    private final SimpleLogger logger = SimpleLogger.getInstance();

    public Stock(String name, double initialPrice) {
        this.name = name;
        this.price = initialPrice;
    }

    // Register (Attach)
    public void register(Trader trader) {
        traders.add(trader);
        logger.log("Trader subscribed to " + name);
    }

    // Unregister (Detach)
    public void unregister(Trader trader) {
        traders.remove(trader);
        logger.log("Trader unsubscribed from " + name);
    }

    // Notify
    public void notifyTraders() {
        for (Trader trader : traders) {
            trader.update(price, name); // Polymorphism in action
        }
    }

    // Set State & Trigger Notification
    public void setPrice(double newPrice) {
        if (newPrice < 0) {
            // Gold Standard: Exception Handling & Defensive Programming
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        if (price != newPrice) {
            price = newPrice;
            logger.log("\n--- " + name + " Price Updated to $" + String.format("%.2f", price) + " ---");
            notifyTraders();
        }
    }
}