package polymorphism.payment_processing_system;

public class CreditCardPayment extends PaymentMethod{
    public CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    public void processPayment() {
        double fee;
        fee = getAmount() * 0.03;
        System.out.println("---Credit Card Payment---");
        System.out.println("Amount: R$ " + getAmount());
        System.out.println("Fee: R$ " + fee);
        System.out.println("Total: R$ " + (getAmount() + fee));
    }
}
