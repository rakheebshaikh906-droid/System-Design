
class PetrolEngine {

    void start() {
        System.out.println("Petrol engine started");
    }
}

class Car {

    PetrolEngine engine = new PetrolEngine();

    void startCar() {
        engine.start();
        System.out.println("Car started");
    }
}

public class DIPWrong {
    public static void main(String[] args) {

        Car car = new Car();
        car.startCar();
    }
}
