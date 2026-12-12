package PropertyRule.ClassInvariant;

import java.lang.IllegalArgumentException;

class BankAccount {

    protected double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    void withdraw(double amount) {

        if (amount > balance) {
            throw new IllegalArgumentException(
                    "Insufficient balance");
        }

        balance -= amount;
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    void withdraw(double amount) {

        // Parent's balance rule is broken
        balance -= amount * 2;
    }
}

public class BankAccountBad {

    public static void main(String[] args) {

        BankAccount account = new SavingsAccount(10000);

        account.withdraw(2000);

        System.out.println(account.balance);
    }
}
