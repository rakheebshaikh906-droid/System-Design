class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int multiply(int a, int b) {
        return a * b;
    }
}

class AdditionOnlyCalculator extends Calculator {

    @Override
    int multiply(int a, int b) {

        throw new UnsupportedOperationException(
                "Multiplication not supported");
    }
}

public class CalculatorBadLSP {

    public static void main(String[] args) {

        Calculator calc1 = new Calculator();

        System.out.println(calc1.add(10, 20));
        System.out.println(calc1.multiply(10, 20));

        Calculator calc2 = new AdditionOnlyCalculator();

        System.out.println(calc2.add(10, 20));

        // LSP violation
        System.out.println(calc2.multiply(10, 20));
    }
}