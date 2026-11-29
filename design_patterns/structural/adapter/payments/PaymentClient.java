package design_patterns.structural.adapter.payments;

public class PaymentClient {
    //calling the payment service class but this is tight coupling so avoid this
    //PaymentService payment =new PaymentService();
    //PaypalGateway paypal = new PaypalGateway();

    PaymentService payemnt;

    public PaymentClient(PaymentService payment) {
        this.payment = payment;
    }

    public void makePayment(){
        String result = payment.pay(100, 123);
        if (result.equals("SUCCESS")){
            System.out.println("Payment processed successfully.");
        } else {
            System.out.println("Payment failed.");
        }
    }
}
