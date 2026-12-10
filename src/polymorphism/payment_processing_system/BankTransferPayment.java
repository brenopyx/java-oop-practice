package polymorphism.payment_processing_system;

public class BankTransferPayment extends PaymentMethod{
    public BankTransferPayment(double amount) {
        super(amount);
    }

    @Override
    public void processPayment() {
        double fee;
        fee = 2.00;
        System.out.println("---Bank Transfer Payment---");
        System.out.println("Amount: R$ " + getAmount());
        System.out.println("Fee: R$ " + fee);
        System.out.println("Total: R$ " + (getAmount() + fee));
    }
}
