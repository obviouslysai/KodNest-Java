package Tasks;

public class BankAccount {
    String holderName;
    int accountNumber;
    int balance;

    void setDetails(String holderName, int accountNumber, int balance) {
        this.holderName = holderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void displayDetails() {
        System.out.println("Account Holder Name: " + holderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

}
