
interface Engine {
    void start();
}

class PetrolEngine implements Engine {

    public void start() {
        System.out.println("Petrol engine started");
    }
}

class DieselEngine implements Engine {

    public void start() {
        System.out.println("Diesel engine started");
    }
}

class Car {

    Engine engine;

    Car(Engine engine) {
        this.engine = engine;
    }

    void startCar() {
        engine.start();
        System.out.println("Car started");
    }
}

public class DIPRight {
    public static void main(String[] args) {

        // Petrol engine
        Engine petrol = new PetrolEngine();
        Car car1 = new Car(petrol);
        car1.startCar();

        // Diesel engine
        Engine diesel = new DieselEngine();
        Car car2 = new Car(diesel);
        car2.startCar();
    }
}
