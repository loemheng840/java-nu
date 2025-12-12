package homework002;

import java.util.Scanner;

public class Task4 {

    public static void printMatrix(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int r = (int)(Math.random() * 2); // 0 or 1
                System.out.print(r + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input a number: ");
        int n = sc.nextInt();

        printMatrix(n);
    }
}
