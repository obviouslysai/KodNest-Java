package Terinary;

public class ElectricityBill {
    public static void main(String[] args) {
        int units = 250;
        int bill = units * 6;
        System.out.println((bill > 1000 ? bill - bill * (10.0 / 100) : bill));
    }
}
