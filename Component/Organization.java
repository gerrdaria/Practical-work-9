public class Organization {
    public static void main(String[] args) {
        Department company = new Department("Company");

        Department hr = new Department("HR Department");
        Department it = new Department("IT Department");
        Department backendTeam = new Department("Backend Team");
        Department frontendTeam = new Department("Frontend Team");

        Employee emp1 = new Employee("Anna", "HR Manager", 300000);
        Employee emp2 = new Employee("Ivan", "Recruiter", 200000);
        Employee emp3 = new Employee("Daria", "Backend Developer", 450000);
        Employee emp4 = new Employee("Maksim", "Frontend Developer", 400000);
        Employee emp5 = new Employee("Olga", "Team Lead", 500000);

        Contractor contractor1 = new Contractor("Nurlan", "UI Consultant", 150000);

        hr.add(emp1);
        hr.add(emp2);

        backendTeam.add(emp3);
        backendTeam.add(emp5);

        frontendTeam.add(emp4);
        frontendTeam.add(contractor1);

        it.add(backendTeam);
        it.add(frontendTeam);

        company.add(hr);
        company.add(it);

        System.out.println();
        System.out.println("=== Organization Structure ===");
        company.display("");

        System.out.println();
        System.out.println("=== Budgets ===");
        System.out.println("HR budget: " + hr.getBudget());
        System.out.println("IT budget: " + it.getBudget());
        System.out.println("Company budget: " + company.getBudget());

        System.out.println();
        System.out.println("=== Employee Counts ===");
        System.out.println("HR employee count: " + hr.getEmployeeCount());
        System.out.println("IT employee count: " + it.getEmployeeCount());
        System.out.println("Company employee count: " + company.getEmployeeCount());

        System.out.println();
        System.out.println("=== Change Salary ===");
        emp3.setSalary(480000);
        System.out.println("Updated IT budget: " + it.getBudget());
        System.out.println("Updated Company budget: " + company.getBudget());

        System.out.println();
        System.out.println("=== Search Employee ===");
        OrganizationComponent found = company.findEmployeeByName("Daria");
        if (found != null) {
            found.display("");
        } else {
            System.out.println("Employee not found");
        }

        System.out.println();
        System.out.println("=== All Employees in IT Department ===");
        it.listAllEmployees();
    }
}