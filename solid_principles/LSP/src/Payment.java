package LSP.src;

public interface Payment extends NonRefundablePayments {
    void refund();
}
