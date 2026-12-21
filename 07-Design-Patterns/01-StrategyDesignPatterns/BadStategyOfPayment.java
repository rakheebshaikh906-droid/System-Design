// we used a payment method to pay for an order, but we have a problem: if we
// want to add a new payment method, we have to modify the Order class. This is
// not good because it violates the Open/Closed Principle. We should be able to
// add new payment methods without modifying the Order class.

class Payment {
    void pay(String paymentMethod, int amount) {
        if (paymentMethod.equals("credit card")) {
            System.out.println("Paying with credit card" + amount);
        } else if (paymentMethod.equals("paypal")) {
            System.out.println("Paying with paypal" + amount);
        } else if (paymentMethod.equals("bitcoin")) {
            System.out.println("Paying with bitcoin" + amount);
        } else {
            System.out.println("Payment method not supported");
        }
    }
}

public class BadStategyOfPayment {
    public static void main(String[] args) {
        Payment p = new Payment();
        String creditCard = "credit card";
        String paypal = "paypal";
        p.pay(creditCard, 10000);
        p.pay(paypal, 1000000000);
    }
}