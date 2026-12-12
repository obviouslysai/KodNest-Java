package Tasks;

import java.util.Scanner;

public class StudentApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int roomNumber = sc.nextInt();
        int age = sc.nextInt();

        Student s1 = new Student();
        s1.setDetails(name, roomNumber, age);
        s1.displayDetails();

        sc.close();

    }
}
