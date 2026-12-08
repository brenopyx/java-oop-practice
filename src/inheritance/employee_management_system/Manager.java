package inheritance.employee_management_system;

public class Manager extends Employee {
    private double managementBonus;

    public Manager(String name, String employeeId, double baseSalary, double managementBonus) {
        super(name, employeeId, baseSalary);
        this.setManagementBonus(managementBonus);
    }

    public double getManagementBonus() {
        return managementBonus;
    }

    public void setManagementBonus(double managementBonus) {
        if (managementBonus < 0) throw new IllegalArgumentException("bonus is negative");
        this.managementBonus = managementBonus;
    }

    @Override
    public double calculateSalary() {
         return getBaseSalary() + this.getManagementBonus();

    }
}