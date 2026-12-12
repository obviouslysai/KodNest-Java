package MethodOverload;

public class Restaurent {
    String customerName;

    void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    void displayCustomer() {
        System.out.println("Customer Name: " + customerName);
    }

    void calculateBill(int price) {
        System.out.println("One item Bill: " + price);
    }

    void calculateBill(int price1, int price2) {
        System.out.println("Two items Bill: " + (price1 + price2));
    }

    void calculateBill(int price1, int price2, int price3) {
        System.out.println("Three items Bill: " + (price1 + price2 + price3));
    }
}
