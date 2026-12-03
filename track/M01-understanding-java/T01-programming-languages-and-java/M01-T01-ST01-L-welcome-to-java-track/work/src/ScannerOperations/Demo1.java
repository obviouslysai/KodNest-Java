package ScannerOperations;

import java.util.Scanner;

public class Demo1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter byte value: ");
        byte a = sc.nextByte();
        System.out.println("Byte values is : " + a);
        System.out.println("Enter short value: ");
        short b = sc.nextShort();
        System.out.println("Short value is : " + b);
        System.out.println("Ener int value: ");
        int c = sc.nextInt();
        System.out.println("Int value is : " + c);
        System.out.println("enter long value: ");
        long d = sc.nextLong();
        System.out.println("Long value is: " + d);
        System.out.println("enter float value: ");
        float e = sc.nextFloat();
        System.out.println("Float value is: " + e);
        System.out.println("Enter double value: ");
        double f = sc.nextDouble();
        System.out.println("Double value is: " + f);
        System.out.println("Enter boolean value: ");
        boolean g = sc.nextBoolean();
        System.out.println("Boolean value is: " + g);

        sc.close();
    }
}