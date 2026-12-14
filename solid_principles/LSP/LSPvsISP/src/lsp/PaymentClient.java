package LSP.LSPvsISP.src.lsp;

import java.util.List;

public class PaymentClient {
    public void processTransaction(List<Payment> payments) {
        for (Payment payment : payments) {
            payment.pay(100.0);
        }
    }
}
