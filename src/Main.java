
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            menu();
            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.println("Choose Employee Type:");
                    System.out.println("1. Hourly");
                    System.out.println("2. Salary");
                    int type = scanner.nextInt();

                    if (type == 1) {
                        System.out.print("Enter Hour Salary: ");
                        double hourSalary = scanner.nextDouble();
                        employees.add(new Hour(id, name, hourSalary));

                    } else if (type == 2) {
                        System.out.print("Enter Monthly Salary: ");
                        double monthSalary = scanner.nextDouble();
                        employees.add(new Salary(id, name, monthSalary));

                    } else {
                        System.out.println("Invalid type!");
                    }

                    System.out.println(" Employee added successfully!");
                    break;

                case 2:
                    if (employees.isEmpty()) {
                        System.out.println("⚠ No employees found.");
                    } else {
                        System.out.println("\n--- Employee List ---");
                        for (Employee e : employees) {
                            System.out.println(e);
                        }
                    }
                    break;

                case 3:
                    System.out.println(" Goodbye!");
                    System.exit(0);

                default:
                    System.out.println(" Invalid option!");
            }
        }
    }

    public static void menu() {
        System.out.println("\n=== Employee Menu ===");
        System.out.println("1. Add Employee");
        System.out.println("2. Display Employees");
        System.out.println("3. Exit");
        System.out.print("Choose option: ");
    }
}
