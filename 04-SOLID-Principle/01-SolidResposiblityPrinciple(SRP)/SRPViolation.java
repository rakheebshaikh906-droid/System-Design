// SRP tell as a a class should have do only One thing and do it well. In this
// example we have a class that is doing two things, it is calculating the area
// of a rectangle and also printing the area. This violates the SRP principle.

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

    void calculateMarks(int marks1, int marks2) {
        int totalMarks = marks1 + marks2;
        System.out.println("Total Marks: " + totalMarks);
    }

    int calculateAverage(int marks1, int marks2) {
        int averageMarks = (marks1 + marks2) / 2;
        return averageMarks;
    }

    void parentDetails() {
        System.out.println("Parent Details");
    }
}

public class SRPViolation {
    public static void main(String[] args) {
        student student1 = new student(20, 18);
        student1.printStudentDetails();
        student1.calculateMarks(80, 90);
        int average = student1.calculateAverage(80, 90);
        System.out.println("Average Marks: " + average);
        student1.parentDetails();
    }
}