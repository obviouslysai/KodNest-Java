package Tasks;

public class Student {
    String name;
    int rollnumber;
    int age;

    void setDetails(String name, int rollnumber, int age) {
        this.name = name;
        this.rollnumber = rollnumber;
        this.age = age;
    }

    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Student Roll Number: " + rollnumber);
        System.out.println("Student Age: " + age);
    }
}
