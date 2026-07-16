package integration;

import core.PaymentService;
import external.LegacyPayService;

public class StandardLogIntegration implements PaymentService {

    private LegacyPayService legacyService = new LegacyPayService();

    @Override
    public boolean pay(double amount) {
        java.io.PrintStream original = System.out;
        System.setOut(new java.io.PrintStream(new java.io.OutputStream() {
            public void write(int b) { /* discard */ }
        }));

        try {
            legacyService.makePayment(amount);  
        } finally {
            System.setOut(original);             
        }
        System.out.println("[AlphaSoft Log] Payment successful -> TXN-OK :: Amount=" + amount);
        return true;
    }
}
