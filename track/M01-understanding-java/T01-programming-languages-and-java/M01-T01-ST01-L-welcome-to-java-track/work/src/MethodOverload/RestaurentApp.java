package MethodOverload;

public class RestaurentApp {
    public static void main(String[] args) {
        Restaurent rs = new Restaurent();
        rs.setCustomerName("Sai Krishna");
        rs.displayCustomer();
        rs.calculateBill(500);
        rs.calculateBill(500, 350);
        rs.calculateBill(550, 670, 320);
    }
}
