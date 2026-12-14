package OCP.src;

public class Main {
    public static void main(String[] args) {
        PaymentService upi = new UpiService();
        upi.pay();

        PaymentService creditCard = new CCService();
        creditCard.pay();

        PaymentService netbanking = new NetbankingService();
        netbanking.pay();
    }
}
