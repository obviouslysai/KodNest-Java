package Projects1;

public class ShippingCartApp {
    public static void main(String[] args) {
        ShippinCart sc1 = new ShippinCart("Mouse", 500, 10);
        ShippinCart sc2 = new ShippinCart("door mat", 300, 50);
        double bill1 = sc1.calculateTotal();
        double bill2 = sc2.calculateTotal(15);
        System.out.println(bill1);
        System.out.println(bill2);
    }
}
