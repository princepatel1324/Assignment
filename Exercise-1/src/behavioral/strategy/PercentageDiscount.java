package behavioral.strategy;

public class PercentageDiscount implements DiscountStrategy {
    private final double percent;

    public PercentageDiscount(double percent) {
        if (percent < 0 || percent > 1.0) {
            throw new IllegalArgumentException("Percentage must be between 0.0 and 1.0.");
        }
        this.percent = percent;
    }

    @Override
    public double calculateDiscount(double totalAmount) {
        return totalAmount * percent;
    }
}