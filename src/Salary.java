
public class Salary extends Employee {
    private double monthSalary;

    public Salary(int id, String name, double monthSalary) {
        super(id, name);
        this.monthSalary = monthSalary;
    }

    @Override
    public String getType() {
        return "Salary Employee";
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Type: Salary, Monthly Salary: $" + monthSalary;
    }
}
