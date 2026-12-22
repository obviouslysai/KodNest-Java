package Projects1;

public class ProductBilling {
    public static void main(String[] args) {
        Product p1 = new Product(12, "mouse", 499, 10);
        p1.display();
        System.out.println(p1.totalCost());
        System.out.println(p1.totalCost(10));
    }
}
