class DatabaseConnection {
    DatabaseConnection() {
        System.out.println("Database Connected");
    }
}

public class badExampleofSDP {
    public static void main(String[] args) {

        DatabaseConnection db1 = new DatabaseConnection();
        DatabaseConnection db2 = new DatabaseConnection();
        DatabaseConnection db3 = new DatabaseConnection();
        System.out.println(db2);
        System.out.println(db1 == db2);
        System.out.println(db2 == db3);
    }
}