public class Hour extends Employee {
    private double hourSalary;

    public Hour(int id, String name, double hourSalary) {
        super(id, name);
        this.hourSalary = hourSalary;
    }

    @Override
    public String getType() {
        return "Hourly Employee";
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Type: Hourly, Hour Salary: $" + hourSalary;
    }
}
