package polymorphism.payment_processing_system;

public class PaymentMethod {
    private double amount;

    public PaymentMethod(double amount) {
        this.setAmount(amount);
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        this.amount = amount;
    }

    public void processPayment() {
        System.out.println("Processing Payment");
    }
}
