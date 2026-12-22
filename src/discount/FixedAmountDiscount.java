package discount;

public class FixedAmountDiscount implements DiscountStrategy {
    private final double amount;

    public FixedAmountDiscount(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Discount amount cannot be negative.");
        }
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public double apply(double originalTotal) {
        double discounted = originalTotal - amount;
        return discounted < 0 ? 0.0 : discounted;
    }
}
