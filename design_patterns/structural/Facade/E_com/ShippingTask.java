package design_patterns.structural.Facade.E_com;

public class ShippingTask implements OrderTask {

    @Override
    public void execute(String productId, double amount) {
        System.out.println("Shipment initiated for " + productId);
    }
}
