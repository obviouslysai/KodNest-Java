package Terinary;

public class Grade {
    public static void main(String[] args) {
        int marks = 70;
        String res = ((marks > 75) ? ((marks > 90) ? "Grade A" : "GradeB") : "Grade C");
        System.out.println(res);
    }
}
