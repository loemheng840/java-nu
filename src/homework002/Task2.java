package homework002;

import java.util.Scanner;

public class Task2 {

    // 1. Show Menu
    public static void showMenu() {
        System.out.println("MENU");
        System.out.println("1: Add");
        System.out.println("2: Subtract");
        System.out.println("3: Multiply");
        System.out.println("4: Divide");
        System.out.println("5: Modulus");
        System.out.println("6: Exit");
    }

    // 2. Add
    public static int add(int a, int b) { return a + b; }

    // 3. Subtract
    public static int subtract(int a, int b) { return a - b; }

    // 4. Multiply
    public static int multiply(int a, int b) { return a * b; }

    // 5. Divide
    public static double divide(int a, int b) { return (double) a / b; }

    // 6. Modulus
    public static int modulus(int a, int b) { return a % b; }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char again;

        do {
            showMenu();
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            if (choice == 6) {
                System.out.println("Exiting program.");
                break;
            }

            System.out.print("Enter number1: ");
            int n1 = sc.nextInt();
            System.out.print("Enter number2: ");
            int n2 = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("The result is " + add(n1, n2));
                    break;
                case 2:
                    System.out.println("The result is " + subtract(n1, n2));
                    break;
                case 3:
                    System.out.println("The result is " + multiply(n1, n2));
                    break;
                case 4:
                    System.out.println("The result is " + divide(n1, n2));
                    break;
                case 5:
                    System.out.println("The result is " + modulus(n1, n2));
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

            System.out.print("Do you want to perform another operation (Y or N)? ");
            again = sc.next().charAt(0);

        } while (again == 'Y' || again == 'y');
    }
}
