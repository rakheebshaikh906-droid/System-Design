
/* Encapsulation 
-> Encapsulation is a process of wrapping code and data together into a single unit.
It is achieved by making the fields of a class private and providing public methods
to access and modify them.
*/
class BankAccount {

    private String accountHolder;
    private long accountNumber;
    private double balance;

    // Constructor
    BankAccount(String accountHolder, long accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        setBalance(balance);
    }

    // Getters
    public String getAccountHolder() {
        return accountHolder;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // Setters
    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Invalid balance!");
        }
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Invalid amount or insufficient balance");
        }
    }
}

public class EncapsulationExample {
    public static void main(String[] args) {

        BankAccount account = new BankAccount("Rakheeb", 123456789, 50000);

        // Getters
        System.out.println("Name: " + account.getAccountHolder());
        System.out.println("Account: " + account.getAccountNumber());
        System.out.println("Balance: " + account.getBalance());

        // Setter
        account.setAccountHolder("Shaikh Rakheeb");

        // Deposit and Withdraw
        account.deposit(5000);
        account.withdraw(2000);

        System.out.println("Updated Name: " + account.getAccountHolder());
        System.out.println("Final Balance: " + account.getBalance());
    }
}
