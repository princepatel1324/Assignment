package behavioral.observer;

public class ObserverDemo {

    public static void run() {
        System.out.println("\n=========================================================");
        System.out.println("BEHAVIORAL PATTERN 1: OBSERVER (Stock Tracker)");
        System.out.println("=========================================================");

        Stock techStock = new Stock("TECH", 150.0);

        // Trader 1 (Jeel): Simple display observer
        Trader jeel = (price, stockName) -> {
            System.out.println("  [Jeel]: New Price! " + stockName + ": $" + String.format("%.2f", price));
        };

        // Trader 2 (Harsh): Algorithmic observer with conditional logic
        Trader harsh = (price, stockName) -> {
            if (price < 152.0) {
                System.out.println("  [Harsh - Algo]: Price below threshold, HOLDING.");
            } else {
                System.out.println("  [Harsh - Algo]: Price RISING, executing BUY order!");
            }
        };

        // 1. Register both observers
        techStock.register(jeel);
        techStock.register(harsh);

        // 2. State Change 1: Notifying both observers
        System.out.println("\n--- ACTION 1: Setting Price to $152.50 (Notifying 2 Traders) ---");
        techStock.setPrice(152.5);

        // 3. Unregister Trader 1 (Jeel)
        System.out.println("\n--- ACTION 2: Unregistering Trader Jeel ---");
        techStock.unregister(jeel);

        // 4. State Change 2: Notifying only the remaining observer (Harsh)
        System.out.println("\n--- ACTION 3: Setting Price to $151.00 (Notifying 1 Trader) ---");
        techStock.setPrice(151.0);
    }
}