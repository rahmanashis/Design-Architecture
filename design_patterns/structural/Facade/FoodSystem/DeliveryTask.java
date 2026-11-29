package design_patterns.structural.Facade.FoodSystem;

public class DeliveryTask implements FoodOrderTask {

    @Override
    public void execute(String customerId, String foodName, double amount) {

        System.out.println("Arranging delivery for: " + foodName);
    }
}