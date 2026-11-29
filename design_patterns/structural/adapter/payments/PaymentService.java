package design_patterns.structural.adapter.payments;

//public class PaymentService {
//    public String pay(int amount, int coustomerId) {
//        //return logic to be aded here
//        return "Payment of " + amount + " for customer " + coustomerId + " processed successfully.";
//    }
//
////try to implement the adapter pattern to make the payment service compatible with the PaypalGateway class.
////this is tight coupling between the PaymentService and PaypalGateway classes. so create an adapter class
//design_patterns.structural.adapter.payements.PaypalGateway paypal = new design_patterns.structural.adapter.payements.PaypalGateway();
//
//    public String pay(int amount, int coustomerId) {
//        double result = paypal.doTransaction( double valueOf(amount), coustomerId);
//        if (result == 1) {
//            return "SUCCESS";
//        } else {
//            return "FAILURE";
//        }
//    }
//}

    //create an interface for the payment service class
public interface PaymentService{
    public String pay(int amount, int coustomerId);
}