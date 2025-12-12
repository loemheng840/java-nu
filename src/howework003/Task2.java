package howework003;

import java.util.Scanner;

public class Task2 {

    static final int MAX = 100;
    static String[] accName = new String[MAX];
    static int[] accNum = new int[MAX];
    static double[] balance = new double[MAX];
    static int count = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            showMenu();
            System.out.print("Choose (0-5): ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addAccount(sc);
                case 2 -> viewAccounts();
                case 3 -> deposit(sc);
                case 4 -> withdrawal(sc);
                case 5 -> findAccount(sc);
                case 0 -> System.out.println("Exiting program...");
                default -> System.out.println("Invalid option!");
            }

        } while (choice != 0);
    }

    public static void showMenu() {
        System.out.println("\nBank Menu");
        System.out.println("1) Add a new account");
        System.out.println("2) View all accounts");
        System.out.println("3) Deposit account by number");
        System.out.println("4) Withdrawal account by number");
        System.out.println("5) Find account by number");
        System.out.println("0) Exit Program");
    }

    public static void addAccount(Scanner sc) {
        System.out.print("Enter Account Name: ");
        accName[count] = sc.nextLine();

        System.out.print("Enter Account Number: ");
        accNum[count] = sc.nextInt();

        System.out.print("Enter Initial Balance: ");
        balance[count] = sc.nextDouble();

        count++;
        System.out.println("Account added successfully!");
    }

    public static void viewAccounts() {
        if (count == 0) {
            System.out.println("No accounts available.");
            return;
        }

        System.out.println("\nAcc No\tName\tBalance");
        System.out.println("-----------------------------");
        for (int i = 0; i < count; i++) {
            System.out.println(accNum[i] + "\t" + accName[i] + "\t" + balance[i]);
        }
    }

    public static void deposit(Scanner sc) {
        System.out.print("Enter Account Number: ");
        int num = sc.nextInt();

        int index = findIndexByAcc(num);
        if (index == -1) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter deposit amount: ");
        double amount = sc.nextDouble();

        balance[index] += amount;
        System.out.println("Deposit successful!");
    }

    public static void withdrawal(Scanner sc) {
        System.out.print("Enter Account Number: ");
        int num = sc.nextInt();

        int index = findIndexByAcc(num);
        if (index == -1) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        if (amount > balance[index]) {
            System.out.println("Insufficient balance!");
            return;
        }

        balance[index] -= amount;
        System.out.println("Withdrawal successful!");
    }

    public static void findAccount(Scanner sc) {
        System.out.print("Enter Account Number: ");
        int num = sc.nextInt();

        int index = findIndexByAcc(num);
        if (index == -1) {
            System.out.println("Account not found!");
            return;
        }

        System.out.println("Account Number: " + accNum[index]);
        System.out.println("Name: " + accName[index]);
        System.out.println("Balance: " + balance[index]);
    }

    public static int findIndexByAcc(int num) {
        for (int i = 0; i < count; i++) {
            if (accNum[i] == num) return i;
        }
        return -1;
    }
}
