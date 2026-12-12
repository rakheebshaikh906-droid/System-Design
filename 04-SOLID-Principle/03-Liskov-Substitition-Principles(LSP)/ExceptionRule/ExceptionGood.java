package ExceptionRule;

import java.io.FileNotFoundException;
import java.io.IOException;

class BankAccount {

    void withdraw(double amount) throws IOException {
        System.out.println("Money withdrawn");
    }
}

class SavingsAccount extends BankAccount {

    @Override
    void withdraw(double amount) throws FileNotFoundException {
        System.out.println("Savings account withdrawal");
    }
}

public class ExceptionGood {

    public static void main(String[] args) {

        BankAccount account = new SavingsAccount();

        try {
            account.withdraw(1000);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}