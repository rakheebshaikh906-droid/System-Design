/* Q) what is inheritance in java?
-> Inheritance is a mechanism in java where a class can inherit the properties and methods 
of another class. The class that inherits is called the subclass, and the class being inherited
from is called the superclass.
 */

class Vehicle {
    public String brand;
    public String model;
    // private int price;
    protected int speed;

    // constructor
    Vehicle(String brand, String model, int speed) {
        this.brand = brand;
        this.model = model;
        this.speed = speed;
    }

    void start() {
        System.out.println("Vehicle is starting");
    }

    void stop() {
        System.out.println("Vehicle is stopping");
    }

    void accelerate() {
        System.out.println("Vehicle is accelerating");
    }

    void brake() {
        System.out.println("Vehicle is braking");
    }

}

class Car extends Vehicle {
    // constructor
    Car(String brand, String model, int speed) {
        super(brand, model, speed);
    }

    void carSpecificMethod() {
        System.out.println("This is a car-specific method.");
    }

    void carGear() {
        System.out.println("Car is 5 gear");
    }
}

class Bike extends Vehicle {
    // constructor
    Bike(String brand, String model, int speed) {
        super(brand, model, speed);
    }

    void bikeSpecificMethod() {
        System.out.println("This is a bike-specific method.");
    }

    void bikeGear() {
        System.out.println("Bike is 6 gear");
    }
}

public class InheritanceExample {
    public static void main(String[] args) {
        Car car = new Car("Toyota", "Camry", 120);
        System.out.println("Car Brand: " + car.brand);
        System.out.println("Car Model: " + car.model);
        System.out.println("Car Speed: " + car.speed);
        car.start();
        car.accelerate();
        car.brake();
        car.stop();
        // specific methods of car class
        car.carSpecificMethod();
        car.carGear();

        System.out.println();

        Bike bike = new Bike("Honda", "CBR", 100);
        System.out.println("Bike Brand: " + bike.brand);
        System.out.println("Bike Model: " + bike.model);
        System.out.println("Bike Speed: " + bike.speed);
        bike.start();
        bike.accelerate();
        bike.brake();
        bike.stop();
        // specific methods of bike class
        bike.bikeSpecificMethod();
        bike.bikeGear();

    }
}
