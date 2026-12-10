package polymorphism.payment_processing_system;

public class PixPayment extends PaymentMethod {
    public PixPayment(double amount) {
        super(amount);
    }

    @Override
    public void processPayment() {
        System.out.println("---Pix Payment---");
        System.out.println("Amount: R$ " + getAmount());
    }
}
