package design_patterns.structural.Facade.E_com;
//subsystem 1
public class InventoryTask implements OrderTask {

    @Override
    public void execute(String productId, double amount) {

        System.out.println(
                "Checking stock for " + productId
        );
    }
}
