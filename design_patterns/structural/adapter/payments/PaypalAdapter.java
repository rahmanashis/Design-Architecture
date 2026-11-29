package design_patterns.structural.adapter.payments;

public class PaypalAdapter implements design_patterns.structural.adapter.payments.PaymentService {

    design_patterns.structural.adapter.payments.PaypalGateway paypalGateway; //reference

    public PaypalAdapter(design_patterns.structural.adapter.payments.PaypalGateway paypalGateway) {
        this.paypalGateway = paypalGateway;
    }

    @Override
    public String pay(int amount, int coustomerId) {
        int result= paypalGateway.doTransaction((double) amount, coustomerId);
        if (result == 1) {
            return "SUCCESS";
        } else {
            return "FAILURE";
        }
    }
}
