interface Addable {

    int add(int a, int b);
}

interface Multipliable {

    int multiply(int a, int b);
}

class BasicCalculator implements Addable, Multipliable {

    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }
}

class AdditionOnlyCalculator implements Addable {

    public int add(int a, int b) {
        return a + b;
    }
}

public class CalculatorGoodLSP {

    public static void main(String[] args) {

        Addable calc1 = new BasicCalculator();

        System.out.println("Addition: " + calc1.add(10, 20));

        Multipliable calc2 = new BasicCalculator();

        System.out.println(
                "Multiplication: " + calc2.multiply(10, 20));

        Addable calc3 = new AdditionOnlyCalculator();

        System.out.println(
                "Addition Only: " + calc3.add(10, 20));
    }
}