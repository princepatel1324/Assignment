import behavioral.observer.ObserverDemo;
import behavioral.strategy.DiscountStrategy;
import behavioral.strategy.FixedDiscount;
import behavioral.strategy.Order;
import behavioral.strategy.PercentageDiscount;
import creational.CreationalDemo;
import structural.StructuralDemo;
import smarthome.ui.ConsoleUI;

// This file is the required long-running application entry point [cite: 11]
public class MainApplication {
    public static void main(String[] args) {
        // This is where you would implement the user menu [cite: 11, 12]
        // For now, we run the pattern demos.

        System.out.println("--- Exercise 1: Behavioral Patterns ---");
        ObserverDemo.run(); 

        System.out.println("\n*** 2. STRATEGY PATTERN: Discount Calculator ***");

        try {
            Order customerOrder = new Order(250.00);

            // Strategy 1: Fixed Discount
            DiscountStrategy fixed = new FixedDiscount(50.00);
            customerOrder.setDiscountStrategy(fixed);
            customerOrder.getFinalPrice();

            // Strategy 2: Percentage Discount (runtime change)
            DiscountStrategy twentyPercent = new PercentageDiscount(0.20);
            customerOrder.setDiscountStrategy(twentyPercent);
            customerOrder.getFinalPrice();
            
        } catch (IllegalArgumentException e) {
             System.err.println("ERROR: Invalid input detected: " + e.getMessage());
        }
        CreationalDemo.run();

        StructuralDemo.run();

        
        System.out.println("-------------------------------------------------");
        System.out.println("  HC-2025-26 CODING ASSIGNMENT STARTING");
        System.out.println("  Launching Exercise 2: Smart Home System (Long-Running App)");
        System.out.println("-------------------------------------------------");
        
        // Launch the Console UI for the Smart Home System
        ConsoleUI app = new ConsoleUI();
        app.start();
    }
}