package LSP.src;

public class Crypto implements NonRefundablePayments {
    @Override
    public void pay() {
        System.out.println("Crypto payment done");
    }
}
