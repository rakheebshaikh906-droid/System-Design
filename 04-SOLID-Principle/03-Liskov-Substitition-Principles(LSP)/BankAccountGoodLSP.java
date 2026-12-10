interface Withdrawable {

    void withdraw(double amount);
}

abstract class BankAccount {

    protected double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    double getBalance() {
        return balance;
    }
}

class CurrentAccount extends BankAccount
        implements Withdrawable {

    CurrentAccount(double balance) {
        super(balance);
    }

    public void withdraw(double amount) {

        balance -= amount;
        System.out.println("Current Account Withdrawn: " + amount);
    }
}

class SavingsAccount extends BankAccount
        implements Withdrawable {

    SavingsAccount(double balance) {
        super(balance);
    }

    public void withdraw(double amount) {

        balance -= amount;
        System.out.println("Savings Account Withdrawn: " + amount);
    }
}

class FixedDepositAccount extends BankAccount {

    FixedDepositAccount(double balance) {
        super(balance);
    }

    void closeAfterMaturity() {

        System.out.println("FD closed after maturity");
    }
}

public class BankAccountGoodLSP {

    public static void main(String[] args) {

        BankAccount account1 = new CurrentAccount(10000);
        BankAccount account2 = new SavingsAccount(20000);
        BankAccount account3 = new FixedDepositAccount(50000);

        Withdrawable current = (Withdrawable) account1;
        Withdrawable savings = (Withdrawable) account2;

        current.withdraw(1000);
        savings.withdraw(2000);

        account3.deposit(5000);

        System.out.println(
                "FD Balance: " + account3.getBalance());
    }
}