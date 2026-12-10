// they follow the SRP principle because they have only one reason to change,
// which is to change the way they calculate the area of a shape. If we want to
// add a new shape, we can create a new class that implements the Shape
// interface without modifying the existing classes.

class student {
    public int name;
    public int age;

    public student(int name, int age) {
        this.name = name;
        this.age = age;
    }

    void printStudentDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class MarksCalculator {
    void calculateMarks(int marks1, int marks2) {
        int totalMarks = marks1 + marks2;
        System.out.println("Total Marks: " + totalMarks);
    }

    int calculateAverage(int marks1, int marks2) {
        int averageMarks = (marks1 + marks2) / 2;
        return averageMarks;
    }
}

public class SRPfollowed {
    public static void main(String[] args) {
        student student1 = new student(20, 18);
        student1.printStudentDetails();

        MarksCalculator marksCalculator = new MarksCalculator();
        marksCalculator.calculateMarks(80, 90);
        int average = marksCalculator.calculateAverage(80, 90);
        System.out.println("Average Marks: " + average);
    }
}