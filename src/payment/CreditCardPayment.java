package payment;

public class CreditCardPayment implements Payable, Refundable {
    private final String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    private boolean isValidCardNumber() {
        if (cardNumber == null) {
            return false;
        }
        String digitsOnly = cardNumber.replaceAll("[\\s-]+", "");
        if (digitsOnly.length() != 16) {
            return false;
        }
        for (int i = 0; i < digitsOnly.length(); i++) {
            if (!Character.isDigit(digitsOnly.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean pay(double amount) {
        if (amount < 0 || !isValidCardNumber()) {
            return false;
        }
        System.out.printf("CreditCardPayment: Charged %.2f to card ending in %s%n",
                amount, cardNumber.substring(cardNumber.length() - 4));
        return true;
    }

    @Override
    public void refund(double amount) {
        System.out.printf("CreditCardPayment: Refunded %.2f to card ending in %s%n",
                amount, cardNumber.substring(cardNumber.length() - 4));
    }
}
