package Tasks;

import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String holderName = sc.nextLine();
        int accountNumber = sc.nextInt();
        int balance = sc.nextInt();
        BankAccount ba = new BankAccount();
        ba.setDetails(holderName, accountNumber, balance);
        ba.displayDetails();

        sc.close();
    }
}
