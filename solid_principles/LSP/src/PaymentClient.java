package LSP.src;

import java.util.List;

public class PaymentClient {
    public void processTransaction(List<Payment> payments) {
        for (Payment payment : payments) {
            payment.pay();
            payment.refund();
        }
    }

    public void processTransaction1(List<NonRefundablePayments> payments) {
        for (NonRefundablePayments payment : payments) {
            payment.pay();
        }
    }
}
