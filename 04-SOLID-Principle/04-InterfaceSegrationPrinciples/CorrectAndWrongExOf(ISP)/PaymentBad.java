
interface Payment {
    void pay();

    void refund();

    void scanQR();
}

class UPI implements Payment {

    public void pay() {
        System.out.println("UPI payment successful");
    }

    public void refund() {
        System.out.println("UPI refund successful");
    }

    public void scanQR() {
        System.out.println("Scanning QR code");
    }
}

class Cash implements Payment {

    public void pay() {
        System.out.println("Cash payment successful");
    }

    public void refund() {
        throw new UnsupportedOperationException(
                "Cash does not support online refund");
    }

    public void scanQR() {
        throw new UnsupportedOperationException(
                "Cash does not support QR scanning");
    }
}

public class PaymentBad {
    public static void main(String[] args) {

        Payment cash = new Cash();

        cash.pay();
        cash.scanQR(); // Runtime exception
    }
}
