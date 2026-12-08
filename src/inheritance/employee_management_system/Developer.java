package inheritance.employee_management_system;

public class Developer extends Employee{
    private double bonus;
    public Developer(String name, String employeeId, double baseSalary, double bonus) {
        super(name, employeeId, baseSalary);
        this.setBonus(bonus);
    }

    public double getBonus() {
        return bonus;
    }

    private void setBonus(double bonus) {
        if (bonus < 0) throw new IllegalArgumentException("bonus is negative");
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
         return getBaseSalary() + this.getBonus();
    }
}
