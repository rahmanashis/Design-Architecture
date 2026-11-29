package design_patterns.structural.Facade.FoodSystem;

public class FoodAvailabilityTask implements FoodOrderTask {

    @Override
    public void execute(String customerId, String foodName, double amount) {

        System.out.println("Checking availability of: " + foodName);
    }
}