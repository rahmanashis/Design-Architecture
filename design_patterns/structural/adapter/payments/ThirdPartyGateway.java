package design_patterns.structural.adapter.payements;
public class ThirdPartyGateway {
    public boolean performtransaction(double amount,double cId){
        //return logic to be added here
        System.out.println("Payment of " + amount + " for customer " + cId + " processed successfully.");
        return true;
    }
}
