package Terinary;

public class LeapYear {
    public static void main(String[] args) {
        int year = 2024;
        System.out.println((year % 4 == 0) ? "Leap Year" : "Not Leap Year");
    }
}
