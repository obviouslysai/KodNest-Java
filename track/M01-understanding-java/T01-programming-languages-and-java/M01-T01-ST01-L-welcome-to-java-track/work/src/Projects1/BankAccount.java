package Projects1;

public class BankAccount {
    public static void main(String[] args) {
        Account a1 = new Account(123456789, "Sai", 50000);
        Account a2 = new Account(128934567, "Krishna", 76493);
        a1.deposit(50);
        a1.deposit(-5);
        a1.withdraw(25000);
        a1.withdraw(500000);
        a1.display();
        a2.deposit(100);
        a2.withdraw(6000);
        a2.display();
    }
}
