package design_patterns.structural.Facade.E_com;

public class OrderFacade {

    private OrderTask inventory;
    private OrderTask payment;
    private OrderTask shipping;

    public OrderFacade() {

        this.inventory = new InventoryTask();
        this.payment = new PaymentTask();
        this.shipping = new ShippingTask();
    }

    // Unified simple method
    public void placeOrder(String productId, double amount) {

        inventory.execute(productId, amount);

        payment.execute(productId, amount);

        shipping.execute(productId, amount);
    }
}