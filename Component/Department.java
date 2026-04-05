import java.util.ArrayList;
import java.util.List;

public class Department extends OrganizationComponent {
    private List<OrganizationComponent> components;

    public Department(String name) {
        super(name);
        components = new ArrayList<>();
    }

    @Override
    public void add(OrganizationComponent component) {
        if (component == null) {
            System.out.println("Cannot add null to department: " + name);
            return;
        }

        if (components.contains(component)) {
            System.out.println("Component already exists in department: " + component.getName());
            return;
        }

        components.add(component);
        System.out.println("Added " + component.getName() + " to department " + name);
    }

    @Override
    public void remove(OrganizationComponent component) {
        if (component == null) {
            System.out.println("Cannot remove null from department: " + name);
            return;
        }

        if (!components.contains(component)) {
            System.out.println("Component not found in department: " + component.getName());
            return;
        }

        components.remove(component);
        System.out.println("Removed " + component.getName() + " from department " + name);
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "Department: " + name);
        for (OrganizationComponent component : components) {
            component.display(indent + "   ");
        }
    }

    @Override
    public double getBudget() {
        double totalBudget = 0;
        for (OrganizationComponent component : components) {
            totalBudget += component.getBudget();
        }
        return totalBudget;
    }

    @Override
    public int getEmployeeCount() {
        int totalCount = 0;
        for (OrganizationComponent component : components) {
            totalCount += component.getEmployeeCount();
        }
        return totalCount;
    }

    @Override
    public OrganizationComponent findEmployeeByName(String employeeName) {
        for (OrganizationComponent component : components) {
            OrganizationComponent found = component.findEmployeeByName(employeeName);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    @Override
    public void listAllEmployees() {
        for (OrganizationComponent component : components) {
            component.listAllEmployees();
        }
    }
}