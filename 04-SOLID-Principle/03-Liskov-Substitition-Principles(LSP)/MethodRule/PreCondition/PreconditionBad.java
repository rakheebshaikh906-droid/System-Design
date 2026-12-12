package MethodRule.PreCondition;

import java.lang.IllegalArgumentException;

class BankAccount {

    protected double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    void withdraw(double amount) {

        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException("Invalid amount");
        }

        balance -= amount;

        System.out.println("Withdrawn: " + amount);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    void withdraw(double amount) {

        // Child adds a stricter condition
        if (amount < 500) {
            throw new IllegalArgumentException(
                    "Minimum withdrawal is 500");
        }

        super.withdraw(amount);
    }
}

public class PreconditionBad {

    public static void main(String[] args) {

        BankAccount account = new SavingsAccount(10000);

        account.withdraw(200);
    }
}
