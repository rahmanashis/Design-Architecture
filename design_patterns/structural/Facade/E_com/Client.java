package design_patterns.structural.Facade.E_com;

public class Client {

    public static void main(String[] args) {

        OrderFacade customerOrder = new OrderFacade();

        customerOrder.placeOrder("PROD-999", 3500.00);
    }
}
