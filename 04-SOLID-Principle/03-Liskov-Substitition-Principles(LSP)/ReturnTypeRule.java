
// incorrect code for return type rule
class BankAccount {

    double getBalance() {
        return 1000.0;
    }
}

class SavingsAccount extends BankAccount {

    // @Override
    // // int getBalance() {
    // return 1000;
    // } // that give compile time error because return type is different from
    // superclass method

}

// correct code for return type rule
class BankAccount2 {

    BankAccount2 getAccount() {
        return this;
    }
}

class SavingsAccount2 extends BankAccount2 {

    @Override
    SavingsAccount2 getAccount() {
        return this;
    }
}

public class ReturnTypeRule {

    public static void main(String[] args) {
        BankAccount2 account1 = new BankAccount2();
        System.out.println("Bank Account: " + account1.getAccount());

        SavingsAccount2 account2 = new SavingsAccount2();
        System.out.println("Savings Account: " + account2.getAccount());
    }
}