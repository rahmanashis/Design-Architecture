package design_patterns.structural.adapter.local;

// PaymentService.java
public class PaymentService {

    private final PaymentProcessor paymentProcessor;

    public PaymentService(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public void makePayment(double amount, String phone, String pin) {
        PaymentResult result = paymentProcessor.pay(amount, phone, pin);

        if (result.isSuccess()) {
            System.out.println("Payment Successful! Txn ID: " + result.getTxnId());
        } else {
            System.out.println("Payment Failed: " + result.getError());
        }
    }
}