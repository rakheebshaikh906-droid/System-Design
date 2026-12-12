package MethodRule.PostCondition;

class BankAccount {

    protected double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    void withdraw(double amount) {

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

        // Child does not actually deduct money
        System.out.println("Withdrawal successful");
    }
}

public class PostconditionBad {

    public static void main(String[] args) {

        BankAccount account = new SavingsAccount(10000);

        account.withdraw(2000);

        System.out.println(account.getBalance());
    }
}
