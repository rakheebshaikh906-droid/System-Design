
interface Coder {
    void writeCode();
}

interface Tester {
    void testSoftware();
}

interface Manager {
    void manageTeam();
}

class Developer implements Coder {

    public void writeCode() {
        System.out.println("Developer is writing code");
    }
}

class QAEngineer implements Tester {

    public void testSoftware() {
        System.out.println("QA Engineer is testing software");
    }
}

class TeamManager implements Manager {

    public void manageTeam() {
        System.out.println("Manager is managing the team");
    }
}

public class EmployeeGood {
    public static void main(String[] args) {

        Developer dev = new Developer();
        QAEngineer tester = new QAEngineer();
        TeamManager manager = new TeamManager();

        dev.writeCode();
        tester.testSoftware();
        manager.manageTeam();
    }
}
