package design_patterns.structural.adapter.payments;

import design_patterns.structural.adapter.payements.ThirdPartyGateway;

public class Main {
    public static void main() {
        new paymentClient(new ThirdPartyAdapter(new ThirdPartyGateway())).makePayment();
        //passing particular implementation of that class

        //passing the PaypalAdapter
        new PaymentClient(new PaypalAdapter(new PaypalGateway()));
        }
    }
