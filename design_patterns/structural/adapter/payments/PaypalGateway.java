package design_patterns.structural.adapter.payments;

public class PaypalGateway {
    public int doTransaction(double amount, int cId) { //cId is customer id
        //return logic to be added here
        System.out.println("Payment of " + amount + " for customer " + cId + " processed successfully.");
        return 1;
    }
}
