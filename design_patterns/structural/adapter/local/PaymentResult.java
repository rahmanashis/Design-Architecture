package design_patterns.structural.adapter.local;

// PaymentResult.java
public class PaymentResult {
    private final boolean success;
    private final String txnId;
    private final String error;

    public PaymentResult(boolean success, String txnId, String error) {
        this.success = success;
        this.txnId = txnId;
        this.error = error;
    }

    public boolean isSuccess() {
        return success;
        }
    public String getTxnId() {
        return txnId;
        }
    public String getError() {
        return error;
        }
}
