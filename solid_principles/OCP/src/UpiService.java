package OCP.src;

public class UpiService implements PaymentService {
    @Override
    public void pay() {
        System.out.println("Processing UPI payment");
    }
}
