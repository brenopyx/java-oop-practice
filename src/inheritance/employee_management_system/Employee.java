package inheritance.employee_management_system;

public class Employee {
    private String name;
    private String employeeId;
    private double baseSalary;

    public Employee(String name, String employeeId, double baseSalary) {
        this.setName(name);
        this.setEmployeeId(employeeId);
        this.setBaseSalary(baseSalary);
    }

    public String getName() {
        return name;
    }

    private void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Employee name is invalid");
        }else {
            this.name = name;
        }
    }

    public String getEmployeeId() {
        return employeeId;
    }

    private void setEmployeeId(String employeeId) {
        if (employeeId == null || employeeId.isBlank()) {
            throw new IllegalArgumentException("Employee ID is invalid");
        }else {
            this.employeeId = employeeId;
        }
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    private void setBaseSalary(double baseSalary) {
        if (baseSalary <= 0) {
            throw new IllegalArgumentException("Base salary is invalid");
        }else {
            this.baseSalary = baseSalary;
        }
    }

    public double calculateSalary() {
        return getBaseSalary();
    }
    
    public void showInfo() {
        System.out.println("---" + getName() + " Information---");
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee ID: " + getEmployeeId());
        System.out.println("Salary: " + calculateSalary());
        System.out.println("================================");
    }
}
