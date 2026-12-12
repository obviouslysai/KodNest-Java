package Tasks;

import java.util.Scanner;

public class HotelApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();
        String customerName = sc.nextLine();
        int roomNumber = sc.nextInt();
        int numberOfDays = sc.nextInt();
        int pricePerDay = sc.nextInt();
        hotel.setDetails(customerName, roomNumber, numberOfDays, pricePerDay);
        int total = hotel.calculateBill();
        hotel.displayDetails(total);

        sc.close();
    }
}
