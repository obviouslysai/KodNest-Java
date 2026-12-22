package Projects1;

public class Student {
    String name;
    int rollnumber;
    int sub1Marks;
    int sub2Marks;
    int sub3Marks;

    Student(String name, int rollnumber, int sub1Marks, int sub2Marks, int sub3Marks) {
        this.name = name;
        this.rollnumber = rollnumber;
        this.sub1Marks = sub1Marks;
        this.sub2Marks = sub2Marks;
        this.sub3Marks = sub3Marks;
    }

    int total(int sub1Marks, int sub2Marks, int sub3Marks) {
        return sub1Marks + sub2Marks + sub3Marks;
    }

    int average(int sub1Marks, int sub2Marks, int sub3Marks) {
        return (sub1Marks + sub2Marks + sub3Marks) / 3;
    }

    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number Of the Student: " + rollnumber);
        System.out.println("Subject 1 Marks: " + sub1Marks);
        System.out.println("Subject 2 Marks: " + sub2Marks);
        System.out.println("Subject 3 Marks: " + sub3Marks);
    }
}
