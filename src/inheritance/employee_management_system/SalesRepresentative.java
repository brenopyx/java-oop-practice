package inheritance.employee_management_system;

public class SalesRepresentative extends Employee {
    private double monthlySales;
    private double commissionRate;

    public SalesRepresentative(String name, String employeeID, double baseSalary,
                               double monthlySales, double commissionRate) {
        super(name, employeeID, baseSalary);
        this.setMonthlySales(monthlySales);
        this.setCommissionRate(commissionRate);
    }

    public double getMonthlySales() {
        return monthlySales;
    }

    private void setMonthlySales(double monthlySales) {
        if (monthlySales < 0) {
            throw new IllegalArgumentException("Monthly sales should be greater than 0");
        }
        this.monthlySales = monthlySales;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    private void setCommissionRate(double commissionRate) {
        if (commissionRate <= 0 || commissionRate > 1) {
            throw new IllegalArgumentException("Commission rate should be between 0 and 1");
        }
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + (this.getMonthlySales() * this.getCommissionRate());
    }

}

