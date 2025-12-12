package homework002;

import java.util.Scanner;

public class Task3 {

    public static boolean isValidPassword(String password) {
        if (password.length() < 8) return false;

        int digitCount = 0;
        for (char ch : password.toCharArray()) {
            if (!Character.isLetterOrDigit(ch)) return false;
            if (Character.isDigit(ch)) digitCount++;
        }

        return digitCount >= 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. A password must have at least eight characters.");
        System.out.println("2. A password consists of only letters and digits.");
        System.out.println("3. A password must contain at least two digits.");
        System.out.print("Input a password: ");

        String pass = sc.nextLine();

        if (isValidPassword(pass))
            System.out.println("Password is valid: " + pass);
        else
            System.out.println("Password is NOT valid.");
    }
}
