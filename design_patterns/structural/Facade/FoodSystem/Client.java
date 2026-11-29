package design_patterns.structural.Facade.FoodSystem;

public class Client {

    public static void main(String[] args) {

        FoodOrderFacade customerOrder = new FoodOrderFacade();

        customerOrder.placeOrder("C101", "Burger", 500.00);
    }
}
