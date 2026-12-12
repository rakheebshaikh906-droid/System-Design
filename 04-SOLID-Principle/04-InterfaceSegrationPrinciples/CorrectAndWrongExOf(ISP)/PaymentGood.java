
interface Payable {
    void pay();
}

interface Refundable {
    void refund();
}

interface QRScannable {
    void scanQR();
}

// UPI supports all three features
class UPI implements Payable, Refundable, QRScannable {

    public void pay() {
        System.out.println("UPI payment successful");
    }

    public void refund() {
        System.out.println("UPI refund successful");
    }

    public void scanQR() {
        System.out.println("Scanning UPI QR code");
    }
}

// Card supports payment and refund
class CreditCard implements Payable, Refundable {

    public void pay() {
        System.out.println("Credit card payment successful");
    }

    public void refund() {
        System.out.println("Credit card refund successful");
    }
}

// Cash only supports payment
class Cash implements Payable {

    public void pay() {
        System.out.println("Cash payment successful");
    }
}

public class PaymentGood {
    public static void main(String[] args) {

        UPI upi = new UPI();
        CreditCard card = new CreditCard();
        Cash cash = new Cash();

        upi.pay();
        upi.scanQR();
        upi.refund();

        card.pay();
        card.refund();

        cash.pay();
    }
}
