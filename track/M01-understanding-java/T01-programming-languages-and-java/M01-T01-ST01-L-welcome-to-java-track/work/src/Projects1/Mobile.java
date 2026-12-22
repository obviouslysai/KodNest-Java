package Projects1;

public class Mobile {
    String brand;
    String model;
    int RAM;
    double price;

    Mobile() {
        this.brand = null;
        this.model = null;
        this.RAM = 0;
        this.price = 0.0;
    }

    Mobile(String brand, String model, int RAM, double price) {
        this.brand = brand;
        this.model = model;
        this.RAM = RAM;
        this.price = price;
    }

    void display() {
        System.out.println(brand);
        System.out.println(model);
        System.out.println(RAM);
        System.out.println(price);
    }

    void display(double discount) {
        price = price - (price * (discount / 100.0));
        System.out.println("After " + discount + "% discount the new price: " + price);
    }

}
