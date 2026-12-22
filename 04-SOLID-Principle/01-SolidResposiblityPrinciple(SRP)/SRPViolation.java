
class Rectangle {

    int length;
    int width;

    Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    // Responsibility 1: Calculate area
    int calculateArea() {
        return length * width;
    }

    // Responsibility 2: Print area
    void printArea() {
        System.out.println("Area: " + calculateArea());
    }
}

public class SRPViolation {

    public static void main(String[] args) {

        Rectangle rectangle = new Rectangle(10, 5);

        rectangle.printArea();
    }
}
