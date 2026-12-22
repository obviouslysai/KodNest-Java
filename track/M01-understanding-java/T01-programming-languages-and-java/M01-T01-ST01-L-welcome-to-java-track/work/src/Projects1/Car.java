package Projects1;

public class Car {
    String brand;
    String model;
    double price;
    int year;

    Car(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    Car(String brand, String model, double price, int year) {

        this.brand = brand;
        this.model = model;
        this.price = price;
        this.year = year;
    }

    double discount(int discount) {
        price = (price - (price * (discount / 100.0)));
        return price;
    }

    void display() {
        System.out.println("Car Brand: " + brand);
        System.out.println("Car Model: " + model);
        System.out.println("Car Price: " + price);
        System.out.println("Car Manufacture Year: " + year);
    }
}
