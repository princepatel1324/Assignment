package behavioral.strategy;

import utils.SimpleLogger;

public class Order {
    private final double totalAmount;
    private DiscountStrategy strategy;
    private final SimpleLogger logger = SimpleLogger.getInstance();

    public Order(double totalAmount) {
        if (totalAmount <= 0) {
            throw new IllegalArgumentException("Order total must be positive.");
        }
        this.totalAmount = totalAmount;
    }

    // Setter for strategy (allows runtime change)
    public void setDiscountStrategy(DiscountStrategy strategy) {
        this.strategy = strategy;
        logger.log("Discount strategy set to: " + strategy.getClass().getSimpleName());
    }

    // Delegation to the Strategy
    public double getFinalPrice() {
        if (strategy == null) {
            logger.log("No discount applied.");
            return totalAmount;
        }

        double discount = strategy.calculateDiscount(totalAmount);
        double finalPrice = totalAmount - discount;
        
        logger.log(String.format("Original: $%.2f, Discount: $%.2f, Final: $%.2f", 
                                 totalAmount, discount, finalPrice));

        return finalPrice;
    }
}