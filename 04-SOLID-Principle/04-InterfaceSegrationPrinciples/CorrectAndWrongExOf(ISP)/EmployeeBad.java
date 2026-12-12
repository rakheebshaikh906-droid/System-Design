// Interface Segregation Principle (ISP) says that a class should not be forced to implement 
// interfaces it does not use. In this example, the Employee interface has methods that are
//  not applicable to all types of employees, leading to runtime errors when a Developer
//  tries to test software or manage a team. This violates the ISP, as the Developer class 
// is forced to implement methods that it does not need.
interface Employee {
    void writeCode();

    void testSoftware();

    void manageTeam();
}

class Developer implements Employee {

    public void writeCode() {
        System.out.println("Developer is writing code");
    }

    public void testSoftware() {
        throw new UnsupportedOperationException(
                "Developer does not test software");
    }

    public void manageTeam() {
        throw new UnsupportedOperationException(
                "Developer does not manage team");
    }
}

class Tester implements Employee {

    public void writeCode() {
        throw new UnsupportedOperationException(
                "Tester does not write code");
    }

    public void testSoftware() {
        System.out.println("Tester is testing software");
    }

    public void manageTeam() {
        throw new UnsupportedOperationException(
                "Tester does not manage team");
    }
}

public class EmployeeBad {
    public static void main(String[] args) {

        Employee developer = new Developer();
        developer.writeCode();
        developer.testSoftware(); // Error at runtime
    }
}
