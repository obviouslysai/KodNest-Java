package Constructors;

import java.util.Scanner;

public class ProductApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String productName = sc.nextLine();
        int price = sc.nextInt();
        int quantity = sc.nextInt();
        Product p1 = new Product();
        Product p2 = new Product(productName, price, quantity);
        p1.display();
        p2.display();

        sc.close();
    }
}
