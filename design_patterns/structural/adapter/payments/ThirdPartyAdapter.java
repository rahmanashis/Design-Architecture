package design_patterns.structural.adapter.payments;

public class ThirdPartyAdapter implements design_patterns.structural.adapter.payments.PaymentService {
    private ThirdPartyGateway thirdPartyGateway;

    public ThirdPartyAdapter(ThirdPartyGateway thirdPartyGateway) {
        this.thirdPartyGateway = thirdPartyGateway;
    }

    @Override
    public String pay(int amount, int coustomerId) {
        boolean result= thirdPartyGateway.performtransaction(double.valueOf(amount),double.valueOf(coustomerId));
        if (result) {
            return "SUCCESS";
        } else {
            return "FAILURE";
        }
    }
}
