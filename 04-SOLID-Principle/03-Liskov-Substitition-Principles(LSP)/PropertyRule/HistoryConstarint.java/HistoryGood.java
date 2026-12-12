
class BankAccount {

    private double balance;

    BankAccount(double balance) {

        if (balance < 0) {
            throw new IllegalArgumentException(
                    "Balance cannot be negative");
        }

        this.balance = balance;
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Deposit must be positive");
        }

        balance += amount;
    }

    public void withdraw(double amount) {

        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException(
                    "Invalid withdrawal");
        }

        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(double balance) {
        super(balance);
    }

    // No method to directly modify balance
}

public class HistoryGood {

    public static void main(String[] args) {

        BankAccount account = new SavingsAccount(10000);

        System.out.println("Initial: " + account.getBalance());

        account.deposit(2000);

        System.out.println("After deposit: " + account.getBalance());

        account.withdraw(3000);

        System.out.println("After withdrawal: " + account.getBalance());

        // This will throw an exception
        // account.withdraw(20000);
    }
}
