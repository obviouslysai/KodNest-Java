package ArrayDay3;

import java.util.Scanner;

public class ThreeDArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[][][] = new int[3][3][5];
        System.out.println("Enter Elements: ");
        System.out.println();
        for (int i = 0; i < a.length; i++) {
            System.out.println("For Class" + (i + 1));
            for (int j = 0; j < a[i].length; j++) {
                for (int k = 0; k < a[i][j].length; k++) {
                    a[i][j][k] = sc.nextInt();
                }
            }
            System.out.println();
        }
        System.out.println("Array elements are: ");
        System.out.println();
        for (int i = 0; i < a.length; i++) {
            System.out.println("Class " + (i + 1) + " Elements: ");
            for (int j = 0; j < a[i].length; j++) {
                for (int k = 0; k < a[i][j].length; k++) {
                    System.out.print(a[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
        sc.close();
    }
}