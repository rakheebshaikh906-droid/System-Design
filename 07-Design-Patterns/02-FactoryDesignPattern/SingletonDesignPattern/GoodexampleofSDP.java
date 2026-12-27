class dbconnected {
    private static dbconnected instance;

    private dbconnected() {
        System.out.println("do not share the instance");
    }

    public static dbconnected getinstance() {
        if (instance == null) {
            instance = new dbconnected();
        }
        return instance;
    }
}

public class GoodexampleofSDP {
    public static void main(String[] args) {
        dbconnected d1 = dbconnected.getinstance();
        dbconnected d2 = dbconnected.getinstance();

        System.out.println(d1 == d2);
    }
}