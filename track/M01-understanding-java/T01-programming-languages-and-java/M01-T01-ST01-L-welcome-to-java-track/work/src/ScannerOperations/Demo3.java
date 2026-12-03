package ScannerOperations;

import java.util.Scanner;

public class Demo3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your first name: ");
        String fName = sc.next();
        System.out.println("First name is: " + fName);
        System.out.println("Enter your full name: ");
        String fullName = sc.nextLine();
        System.out.println("Full name is: " + fullName);
        char c = sc.next().charAt(3);
        System.out.println("The character is: " + c);

        sc.close();

    }
}
