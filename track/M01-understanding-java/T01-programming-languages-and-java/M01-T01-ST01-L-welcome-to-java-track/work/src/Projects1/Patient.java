package Projects1;

public class Patient {
    int ID;
    String name;
    int age;
    double consultationFee;

    Patient(int ID, String name, int age, double consultationFee) {
        this.ID = ID;
        this.name = name;
        this.age = age;
        this.consultationFee = consultationFee;
    }

    double bill(int days) {
        return days * consultationFee;
    }

    void display() {
        System.out.println(ID);
        System.out.println(name);
        System.out.println(age);
        System.out.println(consultationFee);
    }
}
