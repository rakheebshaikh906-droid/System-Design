/*static polymorphism is a type of polymorphism that is resolved at compile time.
It is also known as method overloading. In static polymorphism, multiple methods
with the same name but different parameters are defined in the same class. The
method to be executed is determined at compile time based on the method signature.*/

class Calculator {

    // Method to add two integers
    // same name ke different method hunge but uske parameters different hunge ya
    // variable type different hunga

    public int add(int a, int b) {
        return a + b;
    }

    // Method to add three integers
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // Method to add two double values
    public double add(double a, double b) {
        return a + b;
    }
}

public class staticpolymorphisms {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        // Calling the add method with two integers
        int sum1 = calculator.add(5, 10);
        System.out.println("Sum of two integers: " + sum1);

        // Calling the add method with three integers
        int sum2 = calculator.add(5, 10, 15);
        System.out.println("Sum of three integers: " + sum2);

        // Calling the add method with two double values
        double sum3 = calculator.add(5.5, 10.5);
        System.out.println("Sum of two double values: " + sum3);
    }
}