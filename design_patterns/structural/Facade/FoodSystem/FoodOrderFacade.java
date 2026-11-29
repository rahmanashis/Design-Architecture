package design_patterns.structural.Facade.FoodSystem;

public class FoodOrderFacade {

    private FoodOrderTask customerValidation;
    private FoodOrderTask foodAvailability;
    private FoodOrderTask billCalculation;
    private FoodOrderTask payment;
    private FoodOrderTask delivery;

    // Constructor
    public FoodOrderFacade() {

        this.customerValidation = new CustomerValidationTask();
        this.foodAvailability = new FoodAvailabilityTask();
        this.billCalculation = new BillCalculationTask();
        this.payment = new PaymentTask();
        this.delivery = new DeliveryTask();
    }

    // Unified method
    public void placeOrder(String customerId, String foodName, double amount) {

        customerValidation.execute(customerId, foodName, amount);

        foodAvailability.execute(customerId, foodName, amount);

        billCalculation.execute(customerId, foodName, amount);

        payment.execute(customerId, foodName, amount);

        delivery.execute(customerId, foodName, amount);

        System.out.println("Order placed successfully!");
    }
}