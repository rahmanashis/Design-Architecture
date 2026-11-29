package design_patterns.structural.Facade.E_com;

public class PaymentTask implements OrderTask {

    @Override
    public void execute(String productId, double amount) {

        System.out.println(
                "Processing payment: Tk " + amount
        );
    }
}