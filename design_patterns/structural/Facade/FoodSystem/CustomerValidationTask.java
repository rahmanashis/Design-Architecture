package design_patterns.structural.Facade.FoodSystem;

public class CustomerValidationTask implements FoodOrderTask {

    @Override
    public void execute(String customerId, String foodName, double amount) {

        System.out.println("Validating customer: " + customerId);
    }
}