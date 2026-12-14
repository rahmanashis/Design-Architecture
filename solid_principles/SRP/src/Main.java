package SRP.src;
public class Main {
    public static void main(String[] args) {
        OrderService orderService = new OrderService();
        orderService.createOrder();
        orderService.cancelOrder();
        orderService.updateOrder();

        PaymentService paymentService = new PaymentService();
        paymentService.processPayment();
        paymentService.processRefund();

        NotificationService notificationService = new NotificationService();
        notificationService.sendEmail();
        notificationService.sendSms();

        BillingService billingService = new BillingService();
        billingService.generateInvoice();
        billingService.downloadInvoicePdf();
    }
}
