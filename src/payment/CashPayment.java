package payment;

public class CashPayment implements Payable {
    @Override
    public boolean pay(double amount) {
        if (amount < 0) {
            return false;
        }
        System.out.printf("CashPayment: Accepted %.2f in cash%n", amount);
        return true;
    }
}
