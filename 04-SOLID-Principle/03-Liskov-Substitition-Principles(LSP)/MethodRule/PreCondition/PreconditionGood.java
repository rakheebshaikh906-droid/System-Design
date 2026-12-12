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

        // Same conditions as parent
        super.withdraw(amount);
    }
}

public class PreconditionGood {

    public static void main(String[] args) {

        BankAccount account = new SavingsAccount(10000);

        account.withdraw(200);
    }
}
