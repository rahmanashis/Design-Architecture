package LSP.src;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        PaymentClient client = new PaymentClient();
        List<Payment> payments = List.of(new CreditCard(), new Upi());
        List<NonRefundablePayments> nonRefundablePayments = List.of(new Crypto());
        client.processTransaction(payments);
        client.processTransaction1(nonRefundablePayments);
    }
}
