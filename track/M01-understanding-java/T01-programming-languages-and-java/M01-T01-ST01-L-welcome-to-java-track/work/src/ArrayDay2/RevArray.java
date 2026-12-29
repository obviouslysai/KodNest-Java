package ArrayDay2;

import java.util.Scanner;

public class RevArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter N value: ");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter " + n + " Number of Array Elements: ");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        int j = a.length - 1;
        int rev[] = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            rev[j] = a[i];
            j--;
        }
        System.out.println("Normal Array: ");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
        System.out.println("Reversed Array:");
        for (int i = 0; i < a.length; i++) {
            System.out.print(rev[i] + " ");
        }
        sc.close();
    }
}