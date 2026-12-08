package inheritance.employee_management_system;

public class Main {
    public static void main(String[] args) {

        // 1. Creating employees
        Developer developer = new Developer("John", "DEV001", 5000, 1000);

        Manager manager = new Manager("Sarah", "MNG001", 8000, 2000);

        SalesRepresentative salesRepresentative =
                new SalesRepresentative("Michael", "SAL001", 2500, 20000, 0.05);

        // 2. Displaying employee information
        System.out.println("========== EMPLOYEE INFORMATION ==========");

        developer.showInfo();
        manager.showInfo();
        salesRepresentative.showInfo();

        // 3. Testing salary calculations
        System.out.println("\n========== SALARY CALCULATIONS ==========");

        System.out.println("Developer salary: R$ " + developer.calculateSalary());
        System.out.println("Manager salary: R$ " + manager.calculateSalary());
        System.out.println("Sales Representative salary: R$ " +
                salesRepresentative.calculateSalary());


        // 5. Testing invalid employee information
        System.out.println("\n========== VALIDATION TESTS ==========");

        try {
            Developer invalidDeveloper =
                    new Developer("", "DEV002", 5000, 1000);
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid employee: " + error.getMessage());
        }

        try {
            Manager invalidManager =
                    new Manager("Robert", "MNG002", -8000, 2000);
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid employee: " + error.getMessage());
        }

        try {
            Developer invalidBonus =
                    new Developer("David", "DEV003", 5000, -1000);
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid bonus: " + error.getMessage());
        }

        try {
            SalesRepresentative invalidSales =
                    new SalesRepresentative("Peter", "SAL002", 2500, -20000, 0.05);
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid monthly sales: " + error.getMessage());
        }

        try {
            SalesRepresentative invalidCommission =
                    new SalesRepresentative("James", "SAL003", 2500, 20000, 0);
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid commission rate: " + error.getMessage());
        }
    }
}
