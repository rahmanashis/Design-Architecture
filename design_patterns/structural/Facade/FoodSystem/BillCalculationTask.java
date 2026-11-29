package design_patterns.structural.Facade.FoodSystem;

public class BillCalculationTask implements FoodOrderTask {

    @Override
    public void execute(String customerId, String foodName, double amount) {

        System.out.println("Calculating total bill: Tk " + amount);
    }
}
