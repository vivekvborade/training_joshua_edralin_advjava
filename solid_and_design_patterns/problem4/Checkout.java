import java.math.BigDecimal;
import java.util.Objects;

public class Checkout {

    interface PaymentStrategy {
        String pay(BigDecimal amount);
    }

    static class CardPayment implements PaymentStrategy {
        private static final int VISIBLE_DIGITS = 4;
        private final String cardNumber;

        CardPayment(String cardNumber) {
            if (cardNumber == null || cardNumber.length() < VISIBLE_DIGITS) {
                throw new IllegalArgumentException("Invalid card number");
            }
            this.cardNumber = cardNumber;
        }

        @Override
        public String pay(BigDecimal amount) {
            String lastDigits = cardNumber.substring(cardNumber.length() - VISIBLE_DIGITS);
            return "Paid " + amount + " by card ending " + lastDigits;
        }
    }

    static class UpiPayment implements PaymentStrategy {
        private final String upiId;

        UpiPayment(String upiId) {
            if (upiId == null || !upiId.contains("@")) {
                throw new IllegalArgumentException("Invalid UPI ID");
            }
            this.upiId = upiId;
        }

        @Override
        public String pay(BigDecimal amount) {
            return "Paid " + amount + " via UPI " + upiId;
        }
    }

    private PaymentStrategy strategy;

    public Checkout(PaymentStrategy strategy) {
        setStrategy(strategy);
    }

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy, "strategy is required");
    }

    public String complete(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        return strategy.pay(amount);
    }

    public static void main(String[] args) {
        Checkout checkout = new Checkout(new CardPayment("4111222233334444"));
        System.out.println(checkout.complete(new BigDecimal("499.00"))); // Paid 499.00 by card ending 4444

        checkout.setStrategy(new UpiPayment("josh@okbank"));
        System.out.println(checkout.complete(new BigDecimal("250.00"))); // Paid 250.00 via UPI josh@okbank
    }
}