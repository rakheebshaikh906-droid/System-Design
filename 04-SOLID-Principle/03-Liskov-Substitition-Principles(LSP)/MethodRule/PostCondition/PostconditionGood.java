package MethodRule.PostCondition;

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

        System.out.println("Withdrawal successful");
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

        super.withdraw(amount);

        System.out.println("Savings withdrawal completed");
    }
}

public class PostconditionGood {

    public static void main(String[] args) {

        BankAccount account = new SavingsAccount(10000);

        account.withdraw(2000);

        System.out.println("Balance: " + account.getBalance());
    }
}
