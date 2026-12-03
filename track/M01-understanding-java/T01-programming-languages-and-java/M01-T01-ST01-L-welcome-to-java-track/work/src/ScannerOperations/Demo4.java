package ScannerOperations;

import java.util.Scanner;

public class Demo4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age: ");
        int age = sc.nextInt();
        System.out.println("Age: " + age);
        System.out.println("Enter you height: ");
        float height = sc.nextFloat();
        System.out.println("Height: " + height);
        sc.nextLine();
        System.out.println("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Name: " + name);
        sc.close();
    }
}
