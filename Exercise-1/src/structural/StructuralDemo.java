package structural;

import structural.adapter.*;
import structural.decorator.*;
import utils.SimpleLogger;

public class StructuralDemo { // <--- ADD THIS CLASS DECLARATION

    private static final SimpleLogger logger = SimpleLogger.getInstance(); // <--- Initialize logger inside the class

    public static void run() {
        // All demo code goes here
        logger.log("Starting Structural Patterns Demo...");
        
        System.out.println("\n=============================================");
        System.out.println("STRUCTURAL PATTERN DEMOS");
        System.out.println("=============================================");

        // ---------------------------------------------------------------------
        // 1. ADAPTER PATTERN DEMO
        // ---------------------------------------------------------------------
        System.out.println("\n--- STRUCTURAL 1: Adapter Pattern (Payment Integration) ---");
        
        LegacyPaymentGateway legacy = new LegacyPaymentGateway();
        ModernPaymentProcessor processor = new PaymentAdapter(legacy);
        
        System.out.println("ACTION: Client calls modern 'pay(99.99)' method.");
        processor.pay(99.99); 
        
        System.out.println("ACTION: Client calls modern 'checkStatus(...)' method.");
        processor.checkStatus("TXN-456789");
        
        // ---------------------------------------------------------------------
        // 2. DECORATOR PATTERN DEMO
        // ---------------------------------------------------------------------
        System.out.println("\n--- STRUCTURAL 2: Decorator Pattern (Coffee Customization) ---");
        
        Coffee basicCoffee = new SimpleCoffee();
        
        // Decorate with Milk AND Sugar (stacking decorators)
        Coffee coffeeWithMilk = new MilkDecorator(basicCoffee);
        Coffee complexCoffee = new SugarDecorator(coffeeWithMilk);

        System.out.println("ACTION: Decorating base coffee with Milk, then Sugar.");
        logger.log("Order 2: " + complexCoffee.getDescription() + " | Cost: $" + String.format("%.2f", complexCoffee.getCost()));
    }
} // <--- END OF CLASS DECLARATION