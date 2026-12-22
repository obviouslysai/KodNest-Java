package Projects1;

public class Account {
    int accountNumber;
    String holderName;
    int balance;

    Account(int accountNumber, String holderName, int balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    void deposit(int amount) {
        if (amount >= 0) {
            balance = balance + amount;
            System.out.println("Deposit Completed");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    void withdraw(int amount) {
        if (amount <= balance && amount >= 0) {
            balance = balance - amount;
            System.out.println("Withdrawl completed");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    void display() {
        System.out.println("Balance of the account is: " + balance);
        System.out.println();
    }
}
