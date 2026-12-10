package polymorphism.payment_processing_system;

import level1_basics.exercise04_CustomerBankAccount.BankAccount;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<PaymentMethod>  paymentMethods = new ArrayList<>();

        CreditCardPayment creditCardPayment = new CreditCardPayment(300);
        PixPayment pixPayment = new PixPayment(500);
        BankTransferPayment bankTransferPayment = new BankTransferPayment(600);

        paymentMethods.add(creditCardPayment);
        paymentMethods.add(pixPayment);
        paymentMethods.add(bankTransferPayment);

        System.out.println("--- Payment Methods ---");
        for (PaymentMethod paymentMethod : paymentMethods) {
            paymentMethod.processPayment();
            System.out.println("====================");
        }
    }
}
