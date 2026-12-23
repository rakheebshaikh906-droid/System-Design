
interface TravelsToHome {
    void start();
}

class Bike implements TravelsToHome {
    public void start() {
        System.out.println("We travel using Bike");
    }
}

class Walk implements TravelsToHome {
    public void start() {
        System.out.println("We travel by Walking");
    }
}

class Car implements TravelsToHome {
    public void start() {
        System.out.println("We travel using Car");
    }
}

// Factory Class
class TravelFactory {

    public static TravelsToHome travels(String type) {

        if (type.equalsIgnoreCase("bike")) {
            return new Bike();

        } else if (type.equalsIgnoreCase("walk")) {
            return new Walk();

        } else if (type.equalsIgnoreCase("car")) {
            return new Car();

        } else {
            throw new IllegalArgumentException(
                    "Travel type not supported");
        }
    }
}

// Main Class
public class GoodDesignPattern {

    public static void main(String[] args) {

        TravelsToHome travel1 = TravelFactory.travels("bike");

        travel1.start();

        TravelsToHome travel2 = TravelFactory.travels("walk");

        travel2.start();

        TravelsToHome travel3 = TravelFactory.travels("car");

        travel3.start();
    }
}
