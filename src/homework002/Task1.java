package homework002;

import java.util.Scanner;

public class Task1 {
    public static int countWords(String str) {
        if (str == null || str.trim().isEmpty()) return 0;
        String[] words = str.trim().split("\\s+");
        return words.length;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input the string: ");
        String input = sc.nextLine();

        int count = countWords(input);
        System.out.println("Number of words in the string: " + count);
    }
}
