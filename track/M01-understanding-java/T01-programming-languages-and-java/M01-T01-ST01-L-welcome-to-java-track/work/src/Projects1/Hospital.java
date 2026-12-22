package Projects1;

public class Hospital {
    public static void main(String[] args) {
        Patient p1 = new Patient(145, "Raja", 22, 240);
        Patient p2 = new Patient(143, "Rani", 34, 422);
        p1.display();
        System.out.println("Total Bill: " + p1.bill(10));
        p2.display();
        System.out.println("Total Bill: " + p2.bill(15));
    }
}
