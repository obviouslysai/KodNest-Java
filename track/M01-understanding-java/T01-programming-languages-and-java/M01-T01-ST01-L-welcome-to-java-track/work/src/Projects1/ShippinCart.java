package Projects1;

public class ShippinCart {
    String name;
    double price;
    int quantity;

    ShippinCart(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double calculateTotal() {
        return price * quantity;
    }

    double calculateTotal(double discount) {
        price = price - price * (discount / 100.0);
        return price * quantity;
    }
}
