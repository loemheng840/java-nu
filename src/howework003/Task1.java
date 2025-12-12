package howework003;

import java.util.Scanner;

public class Task1 {

    static final int MAX = 100;
    static int[] ids = new int[MAX];
    static String[] names = new String[MAX];
    static double[] salaries = new double[MAX];
    static int count = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            showMenu();
            System.out.print("Please select an option (0-6): ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addEmployee(sc);
                case 2 -> viewEmployees();
                case 3 -> updateEmployee(sc);
                case 4 -> deleteEmployee(sc);
                case 5 -> highestLowestSalary();
                case 6 -> sortById();
                case 0 -> System.out.println("Exiting program...");
                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    public static void showMenu() {
        System.out.println("\nMain Menu");
        System.out.println("1) Add a new employee");
        System.out.println("2) View all employees");
        System.out.println("3) Update employee");
        System.out.println("4) Delete employee");
        System.out.println("5) Find highest and lowest salaries");
        System.out.println("6) Sort employees by id");
        System.out.println("0) Exit Program");
    }

    public static void addEmployee(Scanner sc) {
        char again;
        do {
            System.out.print("Enter Employee ID: ");
            ids[count] = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Employee Name: ");
            names[count] = sc.nextLine();

            System.out.print("Enter Employee Salary: ");
            salaries[count] = sc.nextDouble();

            count++;

            System.out.print("Do you want to input another (Y/N): ");
            again = sc.next().charAt(0);

        } while (again == 'Y' || again == 'y');
    }

    public static void viewEmployees() {
        if (count == 0) {
            System.out.println("No employees available.");
            return;
        }
        System.out.println("\nID\tName\tSalary");
        System.out.println("-------------------------------");
        for (int i = 0; i < count; i++) {
            System.out.println(ids[i] + "\t" + names[i] + "\t" + salaries[i]);
        }
    }

    public static void updateEmployee(Scanner sc) {
        System.out.print("Enter employee ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        int index = findIndexById(id);
        if (index == -1) {
            System.out.println("Employee not found!");
            return;
        }

        System.out.print("Enter new name: ");
        names[index] = sc.nextLine();

        System.out.print("Enter new salary: ");
        salaries[index] = sc.nextDouble();

        System.out.println("Employee updated successfully!");
    }

    public static void deleteEmployee(Scanner sc) {
        System.out.print("Enter employee ID to delete: ");
        int id = sc.nextInt();

        int index = findIndexById(id);
        if (index == -1) {
            System.out.println("Employee not found!");
            return;
        }

        for (int i = index; i < count - 1; i++) {
            ids[i] = ids[i + 1];
            names[i] = names[i + 1];
            salaries[i] = salaries[i + 1];
        }
        count--;

        System.out.println("Employee deleted successfully!");
    }

    public static void highestLowestSalary() {
        if (count == 0) {
            System.out.println("No employees available.");
            return;
        }

        double max = salaries[0], min = salaries[0];
        int maxIndex = 0, minIndex = 0;

        for (int i = 1; i < count; i++) {
            if (salaries[i] > max) { max = salaries[i]; maxIndex = i; }
            if (salaries[i] < min) { min = salaries[i]; minIndex = i; }
        }

        System.out.println("Highest Salary: " + max + " (Employee: " + names[maxIndex] + ")");
        System.out.println("Lowest Salary : " + min + " (Employee: " + names[minIndex] + ")");
    }

    public static void sortById() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (ids[i] > ids[j]) {
                    int tempId = ids[i];
                    ids[i] = ids[j];
                    ids[j] = tempId;

                    String tempName = names[i];
                    names[i] = names[j];
                    names[j] = tempName;

                    double tempSalary = salaries[i];
                    salaries[i] = salaries[j];
                    salaries[j] = tempSalary;
                }
            }
        }
        System.out.println("Employees sorted by ID successfully!");
    }

    public static int findIndexById(int id) {
        for (int i = 0; i < count; i++) {
            if (ids[i] == id) return i;
        }
        return -1;
    }
}
