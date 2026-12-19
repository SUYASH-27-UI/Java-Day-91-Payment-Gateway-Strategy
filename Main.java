
interface PaymentStrategy {
    boolean pay(double amount);
}

// UPI payment
class UPIPayment implements PaymentStrategy {
    private String upiId;

    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("UPI ID: " + upiId);
        System.out.printf("UPI payment of Rs. %.2f successful.%n", amount);
        return true;
    }
}

// Credit card payment
class CardPayment implements PaymentStrategy {
    private String lastFourDigits;

    public CardPayment(String lastFourDigits) {
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("Card ending with: " + lastFourDigits);
        System.out.printf("Card payment of Rs. %.2f successful.%n", amount);
        return true;
    }
}

// Wallet payment
class WalletPayment implements PaymentStrategy {
    private double balance;

    public WalletPayment(double balance) {
        this.balance = balance;
    }

    @Override
    public boolean pay(double amount) {
        if (balance < amount) {
            System.out.println("Insufficient wallet balance.");
            return false;
        }

        balance -= amount;

        System.out.printf("Wallet payment of Rs. %.2f successful.%n", amount);
        System.out.printf("Remaining balance: Rs. %.2f%n", balance);

        return true;
    }
}

// Checkout service
class CheckoutService {

    public void checkout(double amount, PaymentStrategy strategy) {
        if (amount <= 0) {
            System.out.println("Invalid payment amount.");
            return;
        }

        System.out.printf("%nProcessing payment: Rs. %.2f%n", amount);

        boolean success = strategy.pay(amount);

        if (success) {
            System.out.println("Order confirmed!");
        } else {
            System.out.println("Payment failed. Order not confirmed.");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        CheckoutService checkout = new CheckoutService();

        PaymentStrategy upi =
                new UPIPayment("rahul@upi");

        PaymentStrategy card =
                new CardPayment("1234");

        WalletPayment wallet =
                new WalletPayment(1000);

        System.out.println("===== PAYMENT GATEWAY =====");

        // UPI transaction
        checkout.checkout(1499.50, upi);

        // Card transaction
        checkout.checkout(2499.00, card);

        // Wallet transaction - insufficient balance
        checkout.checkout(1200, wallet);

        // Wallet transaction - successful
        checkout.checkout(500, wallet);
    }
}
