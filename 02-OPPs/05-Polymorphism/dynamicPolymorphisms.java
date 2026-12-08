/*dynamic polymorphism is a type of polymorphism that is resolved at runtime.
It is also known as method overriding. In dynamic polymorphism, a subclass
provides a specific implementation of a method that is already defined in its
superclass. The method to be executed is determined at runtime based on the
object being referred to, rather than the reference type.*/

class vehicle {

    public void start() {
        System.out.println("Vehicle is starting");
    }

    public void stop() {
        System.out.println("Vehicle is stopping");
    }

}

class car extends vehicle {

    @Override
    public void start() {
        System.out.println("Car is starting");
    }

    @Override
    public void stop() {
        System.out.println("Car is stopping");
    }

}

public class dynamicPolymorphisms {
    public static void main(String[] args) {
        vehicle myVehicle = new vehicle();
        myVehicle.start(); // Output: Vehicle is starting
        myVehicle.stop(); // Output: Vehicle is stopping

        vehicle myCar = new car();// Upcasting: car object is referred by vehicle reference
        myCar.start(); // Output: Car is starting
        myCar.stop(); // Output: Car is stopping
    }
}