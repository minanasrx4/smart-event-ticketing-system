package payment;

public class WalletPayment implements Payable, Refundable {
    private double balance;

    public WalletPayment(double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Wallet balance cannot be negative.");
        }
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public boolean pay(double amount) {
        if (amount < 0 || balance < amount) {
            return false;
        }
        balance -= amount;
        System.out.printf("WalletPayment: Paid %.2f (remaining balance: %.2f)%n", amount, balance);
        return true;
    }

    @Override
    public void refund(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Refund amount cannot be negative.");
        }
        balance += amount;
        System.out.printf("WalletPayment: Refunded %.2f (new balance: %.2f)%n", amount, balance);
    }
}
