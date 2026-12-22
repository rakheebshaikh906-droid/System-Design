
interface PaymentStrategy {
    void pay(double amount);
}

// Strategy 1
class UPIPayment implements PaymentStrategy {

    public void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI");
    }
}

// Strategy 2
class CashPayment implements PaymentStrategy {

    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Cash");
    }
}

// Strategy 3
class CardPayment implements PaymentStrategy {

    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Card");
    }
}

// Context
class PaymentService {

    private PaymentStrategy strategy;

    PaymentService(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    void checkout(double amount) {
        strategy.pay(amount);
    }
}

// Main
public class GoodStategyOfPayment {

    public static void main(String[] args) {

        PaymentService upiService = new PaymentService(new UPIPayment());

        upiService.checkout(500);

        PaymentService cashService = new PaymentService(new CashPayment());

        cashService.checkout(300);

        PaymentService cardService = new PaymentService(new CardPayment());

        cardService.checkout(1000);
    }
}
