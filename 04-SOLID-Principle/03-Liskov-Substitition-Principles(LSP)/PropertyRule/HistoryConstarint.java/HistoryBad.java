
class BankAccount {

    protected double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    void withdraw(double amount) {

        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException(
                    "Invalid withdrawal");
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

    // Child adds a method that breaks parent's invariant
    void setBalance(double amount) {
        balance = amount;
    }
}

public class HistoryBad {

    public static void main(String[] args) {

        BankAccount account = new SavingsAccount(10000);

        System.out.println("Initial: " + account.getBalance());

        // Normal withdrawal
        account.withdraw(2000);

        System.out.println("After withdrawal: " + account.getBalance());

        // Child-specific method changes balance illegally
        SavingsAccount savings = (SavingsAccount) account;

        savings.setBalance(-5000);

        System.out.println("Final: " + account.getBalance());
    }
}
