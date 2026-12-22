package Projects1;

public class MobileMangement {
    public static void main(String[] args) {
        double discount = 10;
        Mobile m1 = new Mobile();
        Mobile m2 = new Mobile("Samsung", "s24", 16, 150000);
        m1.display();
        m1.display(discount);
        m2.display();
        m2.display(discount);
    }
}
