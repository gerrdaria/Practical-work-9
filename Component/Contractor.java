public class Contractor extends OrganizationComponent {
    private String role;
    private double fixedPayment;

    public Contractor(String name, String role, double fixedPayment) {
        super(name);
        this.role = role;
        this.fixedPayment = fixedPayment;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "Contractor: " + name +
                ", Role: " + role +
                ", Fixed payment: " + fixedPayment);
    }

    @Override
    public double getBudget() {
        return 0;
    }

    @Override
    public int getEmployeeCount() {
        return 1;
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
        System.out.println("Contractor: " + name + ", Role: " + role);
    }
}