package Projects1;

public class CarShowRoom {
    public static void main(String[] args) {
        Car c1 = new Car("Suzuki", "maruthi", 90000);
        Car c2 = new Car("BMW", "M5", 950000, 2019);
        c1.display();
        System.out.println("After Discount Car Price: " + c1.discount(10));
        System.out.println();
        c2.display();
        System.out.println("After Discount Car Price: " + c2.discount(10));
    }

}
