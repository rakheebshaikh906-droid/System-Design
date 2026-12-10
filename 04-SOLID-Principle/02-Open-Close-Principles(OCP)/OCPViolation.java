//What is Open Close Principle?
//Open Close Principle states that a class should be open for extension but closed for modification.
class Payment {

    void pay(String type) {

        if (type.equals("UPI")) {
            System.out.println("Pay using UPI");
        } else if (type.equals("CARD")) {
            System.out.println("Pay using Card");
        }
    }
}

public class OCPViolation {
    public static void main(String[] args) {
        Payment payment = new Payment();
        payment.pay("UPI");
        payment.pay("CARD");
    }
}