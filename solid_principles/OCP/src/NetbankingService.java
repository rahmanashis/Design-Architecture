package OCP.src;

public class NetbankingService implements PaymentService {
    @Override
    public void pay() {
        System.out.println("Processing Net Banking payment");
    }
}
