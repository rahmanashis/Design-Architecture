package design_patterns.structural.adapter.local;

public class BkashAdapter implements PaymentProcessor {

    private final BkashAPI bkash; //holds adaptee reference

    public BkashAdapter(BkashAPI bkash) {
        this.bkash = bkash;
    }

    @Override
    public PaymentResult pay(double amount, String phoneNumber, String pin) {

        // Step 1 - Authenticate through bkash API
        boolean authenticated = bkash.authenticate(phoneNumber, pin);
        if (!authenticated) {
            return new PaymentResult(false, null, "Authentication failed");
        }

        // Step 2 - Check balance through bKash API
        boolean enough = bkash.hasSufficientBalance(phoneNumber, amount);
        if (!enough) {
            return new PaymentResult(false, null, "Insufficient balance");
        }

        // Step 3 - Actual payment through bKash API
        BkashResponse response = bkash.pay(phoneNumber, amount);

        // Step 4 - Convert bKash response -> PaymentResult
        return new PaymentResult(
                response.isSuccess(),
                response.getTransactionId(),
                response.getError()
        );
    }
}
