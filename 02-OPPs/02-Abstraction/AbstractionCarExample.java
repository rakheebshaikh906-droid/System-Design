
/*Abstraction
-> Abstraction is a process of hiding the implementation details and showing only the 
essential features of an object. It is achieved through abstract classes and interfaces.
*/

//car example of abstraction

abstract class Car {

    String brand;
    String model;

    // Constructor
    Car(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    // Abstract methods
    abstract void start();

    abstract void accelerate();

    abstract void stop();

    // Normal method
    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
    }
}

class BMW extends Car {

    BMW(String brand, String model) {
        super(brand, model);
    }

    @Override
    void start() {
        System.out.println("BMW engine started");
    }

    @Override
    void accelerate() {
        System.out.println("BMW is accelerating");
    }

    @Override
    void stop() {
        System.out.println("BMW stopped");
    }
}

public class AbstractionCarExample {
    public static void main(String[] args) {
        BMW bmw = new BMW("BMW", "M5");
        bmw.displayDetails();
        bmw.start();
        bmw.accelerate();
        bmw.stop();
    }
}