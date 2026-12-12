package ExceptionRule;

class BankAccount {

    void withdraw(double amount) {
        System.out.println("Money withdrawn");
    }
}

class SavingsAccount extends BankAccount {

    // @Override
    // void withdraw(double amount) throws IOException {
    // System.out.println("Money withdrawn");
    // } // this will give compile time error because subclass method cannot throw
    // checked exception which is not declared in superclass method
}

public class ExceptionBad {

    public static void main(String[] args) {
        BankAccount account = new SavingsAccount();
        account.withdraw(1000);
    }
}