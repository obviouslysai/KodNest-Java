package Tasks;

public class Hotel {
    String customerName;
    int roomNumber;
    int numberOfDays;
    int pricePerDay;

    void setDetails(String customerName, int roomNumber, int numberOfDays, int pricePerDay) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.numberOfDays = numberOfDays;
        this.pricePerDay = pricePerDay;
    }

    int calculateBill() {
        int total = 0;
        total = numberOfDays * pricePerDay;
        return total;
    }

    void displayDetails(int total) {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Customer Room Number: " + roomNumber);
        System.out.println("Number Of Days Stayed: " + numberOfDays);
        System.out.println("Price Per Day: " + pricePerDay);
        System.out.println("Total Bill: " + total);
    }
}