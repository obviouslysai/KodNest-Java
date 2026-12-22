package Projects1;

import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.println("Enter Roll Number Of the Student: ");
        int rollnumber = sc.nextInt();
        System.out.println("Enter Subject 1 Marks: ");
        int sub1Marks = sc.nextInt();
        System.out.println("Enter Subject 2 Marks: ");
        int sub2Marks = sc.nextInt();
        System.out.println("Enter Subject 3 Marks: ");
        int sub3Marks = sc.nextInt();
        Student s1 = new Student(name, rollnumber, sub1Marks, sub2Marks, sub3Marks);
        Student s2 = new Student("Sai Krishna", 445, 90, 87, 55);
        s1.display();
        System.out.println("Total Marks Of the Student:" + s1.total(sub1Marks, sub2Marks, sub3Marks));
        System.out.println("Average of the Marks: " + s1.average(sub1Marks, sub2Marks, sub3Marks));
        s2.display();
        System.out.println("Total Marks Of the Student:" + s2.total(90, 87, 55));
        System.out.println("Average of the Marks: " + s2.average(90, 87, 55));

        sc.close();
    }
}
