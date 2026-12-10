class BankAccount {
    protected double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount) {
        balance -= amount;
        System.out.println("Withdrawn: " + amount);
    }

    double getBalance() {
        return balance;
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(double balance) {
        super(balance);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(double balance) {
        super(balance);
    }
}

class FixedDepositAccount extends BankAccount {

    FixedDepositAccount(double balance) {
        super(balance);
    }

    @Override
    void withdraw(double amount) {
        throw new UnsupportedOperationException(
                "Cannot withdraw before maturity");
    }
}

public class BankAccountBadLSP {

    public static void main(String[] args) {

        BankAccount account1 = new CurrentAccount(10000);
        BankAccount account2 = new SavingsAccount(20000);
        BankAccount account3 = new FixedDepositAccount(50000);

        account1.withdraw(1000);
        account2.withdraw(2000);

        // LSP violation
        account3.withdraw(5000);
    }
}