package client;

import core.PaymentService;
import integration.StandardLogIntegration;

public class Main {
    public static void main(String[] args) {
        PaymentService service = new StandardLogIntegration();
        PaymentClient client = new PaymentClient(service);
        client.processPayment(300.0);
    }
}
