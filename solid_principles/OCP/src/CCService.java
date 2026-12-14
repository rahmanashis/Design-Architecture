package OCP.src;

public class CCService implements PaymentService {
    @Override
    public void pay() {
        System.out.println("Processing Credit Card payment");
    }
}
