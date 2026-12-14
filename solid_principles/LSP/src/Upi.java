package LSP.src;

public class Upi implements Payment {
    @Override
    public void pay() {
        System.out.println("Upi Payment Done");
    }

    @Override
    public void refund() {
        System.out.println("Upi Refund Done");
    }

    public void checkBalance() {
        System.out.println("Balance checked");
    }
}
