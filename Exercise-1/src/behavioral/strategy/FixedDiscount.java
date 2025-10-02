package behavioral.strategy;

public class FixedDiscount implements DiscountStrategy {
    private final double fixedAmount;

    public FixedDiscount(double fixedAmount) {
        this.fixedAmount = fixedAmount;
    }

    @Override
    public double calculateDiscount(double totalAmount) {
        // Ensure discount doesn't exceed total amount
        return Math.min(totalAmount, fixedAmount);
    }
}