// signature rule
// -> The signature of the method in the subclass should be the same as the
// signature of the method in the superclass.

// what is signature mathod
// -> The signature of a method refers to the method's name and its parameter
// list (the number and types of parameters). It does not include the return
// type or access modifiers. In Java, for example, two methods are considered to
// have the same signature if they have the same name and parameter types in the
// same order.

// incorrec6 code 0f signature rule 
class BankAccount1 {

    void withdraw(double amount) {
        System.out.println("Withdraw");
    }
}

class SavingsAccount2 extends BankAccount1 {

    // Not overriding: different parameter type
    void withdraw(int amount) {
        System.out.println("Savings withdrawal");
    }
}

// correct code of signature rule
class BankAccount {

    void withdraw(double amount) {
        System.out.println("Withdraw: " + amount);
    }
}

class SavingsAccount extends BankAccount {

    @Override
    void withdraw(double amount) {
        System.out.println("Savings withdrawal: " + amount);
    }
}

public class signatureRule {

    public static void main(String[] args) {
        BankAccount account1 = new BankAccount();
        account1.withdraw(100.0);

        SavingsAccount account2 = new SavingsAccount();
        account2.withdraw(50.0);
    }
}
