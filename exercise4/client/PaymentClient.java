package client;

import core.PaymentService;

public class PaymentClient {
    private PaymentService service;

    public PaymentClient(PaymentService service) {
        this.service = service;
    }

    public void setService(PaymentService service) {
        this.service = service;
    }

    public boolean processPayment(double amount) {
        System.out.println("Client initiating payment...");
        boolean success = service.pay(amount);
        if (success) {
            System.out.println("Payment completed successfully.");
        }
        return success;
    }
}
