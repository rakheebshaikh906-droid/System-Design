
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

public class FactoryBadExample {

    public static void main(String[] args) {

        String type = "bike";

        TravelsToHome travel;

        // Object creation logic is inside main()
        if (type.equalsIgnoreCase("bike")) {
            travel = new Bike();

        } else if (type.equalsIgnoreCase("walk")) {
            travel = new Walk();

        } else if (type.equalsIgnoreCase("car")) {
            travel = new Car();

        } else {
            throw new IllegalArgumentException(
                    "Travel type not supported");
        }

        travel.start();
    }
}
