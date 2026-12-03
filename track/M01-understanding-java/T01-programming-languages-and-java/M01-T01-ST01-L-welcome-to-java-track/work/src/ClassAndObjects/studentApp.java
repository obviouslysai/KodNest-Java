package ClassAndObjects;

public class studentApp {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.roll = 45;
        s1.name = "Sai";
        System.out.println(s1.roll);
        System.out.println(s1.name);
        s1.run();
    }
}
