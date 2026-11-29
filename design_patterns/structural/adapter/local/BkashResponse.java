package design_patterns.structural.adapter.local;
//third party adaptee response

public class BkashResponse {
    private final boolean success;
    private final String transactionId;
    private final String error;

    public BkashResponse(boolean success, String transactionId, String error) {
        this.success = success;
        this.transactionId = transactionId;
        this.error = error;
    }

    public boolean isSuccess() {
        return success;
        }
    public String getTransactionId() {
        return transactionId;
        }
    public String getError() {
        return error;
        }
}