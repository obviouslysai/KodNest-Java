package Projects1;

public class Product {
    int ID;
    String name;
    double price;
    int quantity;

    Product(int ID, String name, double price, int quantity) {
        this.ID = ID;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double totalCost() {
        return price * quantity;
    }

    double totalCost(double discount) {
        price = price - price * (discount / 100);
        return quantity * price;
    }

    void display() {
        System.out.println(ID);
        System.out.println(name);
        System.out.println(price);
        System.out.println(quantity);
    }
}
