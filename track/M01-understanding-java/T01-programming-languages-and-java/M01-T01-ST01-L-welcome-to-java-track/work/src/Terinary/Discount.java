package Terinary;

public class Discount {
    public static void main(String args[]) {
        double price = 2500.0;
        double bill = (price > 2000) ? (price - price * (10.0 / 100)) : price;
        System.out.println(bill);
    }
}