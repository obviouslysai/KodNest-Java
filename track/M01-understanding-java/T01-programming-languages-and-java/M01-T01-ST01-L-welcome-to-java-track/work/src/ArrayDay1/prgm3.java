package ArrayDay1;

import java.util.Scanner;

public class prgm3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int marks[] = new int[5];
        int n = marks.length;
        System.out.println("Enter Marks One by One: ");
        for (int i = 0; i < n; i++) {
            marks[i] = sc.nextInt();
        }
        System.out.println("Marks are: ");
        for (int i = 0; i < n; i++) {
            System.out.println(marks[i]);
        }

        sc.close();
    }
}
