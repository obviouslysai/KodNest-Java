package Constructors;

public class Product {
    String productName;
    int price;
    int quantity;

    Product() {
        productName = "Laptop";
        price = 50000;
        quantity = 1;
    }

    Product(String productName, int price, int quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    void display() {
        System.out.println("Product Name: " + productName);
        System.out.println("Product Price: " + price);
        System.out.println("Product Quantity: " + quantity);
    }
}
