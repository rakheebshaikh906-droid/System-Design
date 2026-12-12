package PropertyRule.ClassInvariant;

import java.lang.IllegalArgumentException;

class BankAccount {

    protected double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    void withdraw(double amount) {

        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException(
                    "Invalid withdrawal amount");
        }

        balance -= amount;
    }

    double getBalance() {
        return balance;
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    void withdraw(double amount) {

        // Preserve parent's withdrawal rules
        super.withdraw(amount);
    }
}

public class BankAccountGood {

    public static void main(String[] args) {

        BankAccount account = new SavingsAccount(10000);

        account.withdraw(2000);

        System.out.println(account.getBalance());
    }
}
