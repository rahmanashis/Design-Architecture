package design_patterns.structural.Facade.FoodSystem;

public class PaymentTask implements FoodOrderTask {

    @Override
    public void execute(String customerId, String foodName, double amount) {

        System.out.println("Processing payment: Tk " + amount);
    }
}
