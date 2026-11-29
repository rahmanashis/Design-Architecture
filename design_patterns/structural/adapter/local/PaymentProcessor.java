package design_patterns.structural.adapter.local;

// PaymentProcessor.java
public interface PaymentProcessor {
    PaymentResult pay(double amount, String phoneNumber, String pin);
}
