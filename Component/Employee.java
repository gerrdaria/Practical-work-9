public class Employee extends OrganizationComponent {
    private String position;
    private double salary;

    public Employee(String name, String position, double salary) {
        super(name);
        this.position = position;
        this.salary = salary;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "Employee: " + name +
                ", Position: " + position +
                ", Salary: " + salary);
    }

    @Override
    public double getBudget() {
        return salary;
    }

    @Override
    public int getEmployeeCount() {
        return 1;
    }

    @Override
    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public OrganizationComponent findEmployeeByName(String employeeName) {
        if (name.equalsIgnoreCase(employeeName)) {
            return this;
        }
        return null;
    }

    @Override
    public void listAllEmployees() {
        System.out.println("Employee: " + name + ", Position: " + position);
    }
}