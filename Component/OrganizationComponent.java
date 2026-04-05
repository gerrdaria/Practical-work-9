public abstract class OrganizationComponent {
    protected String name;

    public OrganizationComponent(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void add(OrganizationComponent component) {
        throw new UnsupportedOperationException("Add operation is not supported");
    }

    public void remove(OrganizationComponent component) {
        throw new UnsupportedOperationException("Remove operation is not supported");
    }

    public abstract void display(String indent);

    public abstract double getBudget();

    public abstract int getEmployeeCount();

    public void setSalary(double salary) {
        throw new UnsupportedOperationException("Set salary is not supported");
    }

    public OrganizationComponent findEmployeeByName(String employeeName) {
        return null;
    }

    public void listAllEmployees() {
    }
}