package design_patterns.structural.adapter.local;

// Main.java
public class Main {
    public static void main(String[] args) {

        BkashAPI bkashAPI = new BkashAPI();
        PaymentProcessor processor = new BkashAdapter(bkashAPI);

        PaymentService service = new PaymentService(processor);

        service.makePayment(1000.0, "0170000000", "12345"); // Success
        service.makePayment(6000.0, "0170000000", "12345"); // Insufficient balance
        service.makePayment(500.0, "0170000000", "0000"); // Authentication failed
    }
}