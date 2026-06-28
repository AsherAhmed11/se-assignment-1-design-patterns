package client;

import core.PaymentFactory;
import core.PaymentService;

public class Main {
    public static void main(String[] args) {
        PaymentClient client = new PaymentClient(PaymentFactory.create("legacy"));
        client.processPayment(120.0);

        System.out.println("[System] Payment provider switched.");
        client.setService(PaymentFactory.create("global"));
        client.processPayment(120.0);
    }
}
