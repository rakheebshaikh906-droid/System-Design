// OCP followed
/*
 * we used abstarction interface and polymorphism to follow the OCP principle.
 * If we want to add a new shape, we can create a new class that implements the Shape
 * interface without modifying the existing classes. This way, we can extend the functionality
 * of the code without changing the existing code.
 */

interface Payment {
    void pay();
}

class UPI implements Payment {
    public void pay() {
        System.out.println("Pay using UPI");
    }
}

class Card implements Payment {
    public void pay() {
        System.out.println("Pay using Card");
    }
}

class cash implements Payment {
    public void pay() {
        System.out.println("Pay using Cash");
    }
}

public class OCPFollowed {
    public static void main(String[] args) {
        Payment upiPayment = new UPI();
        upiPayment.pay();

        Payment cardPayment = new Card();
        cardPayment.pay();

        Payment cashPayment = new cash();
        cashPayment.pay();
    }
}
