// class is a blueprint of object
//object is an instance of class

// we see a car example of class and object

class car {
    String color;
    String model;
    String brand;
    int price;
    int speed;

    void start() {
        System.out.println("car is starting");
    }

    void accelerate() {
        System.out.println("car is accelerating");
    }

    void gear() {
        System.out.println("car is going to 2 gear");
    }

    void stop() {
        System.out.println("car is stopping");
    }
}

// pass they arguments in method
class car2 {
    String color;
    String model;
    String brand;
    int price;
    int speed;

    void start() {
        System.out.println("car is starting");
    }

    void accelerate() {
        System.out.println("car is accelerating");
    }

    void gear() {
        System.out.println("car is going to 2 gear");
    }

    void stop() {
        System.out.println("car is stopping");
    }

    void display(String color, String model, String brand, int price, int speed) {
        this.color = color;
        this.model = model;
        this.brand = brand;
        this.price = price;
        this.speed = speed;

        System.out.println("car color is: " + this.color);
        System.out.println("car model is: " + this.model);
        System.out.println("car brand is: " + this.brand);
        System.out.println("car price is: " + this.price);
        System.out.println("car speed is: " + this.speed);
    }
}

public class ClassAndObjectEx {
    public static void main(String[] args) {
        car c1 = new car();
        c1.color = "red";
        c1.model = "2023";
        c1.brand = "BMW";
        c1.price = 1000000;
        c1.speed = 200;

        System.out.println("car color is: " + c1.color);
        System.out.println("car model is: " + c1.model);
        System.out.println("car brand is: " + c1.brand);
        System.out.println("car price is: " + c1.price);
        System.out.println("car speed is: " + c1.speed);

        c1.start();
        c1.accelerate();
        c1.gear();
        c1.stop();

        // create another object of car2 class
        car2 c3 = new car2();
        c3.display("blue", "2024", "Audi", 1200000, 220);
        c3.start();
        c3.accelerate();
        c3.gear();
        c3.stop();
    }
}
