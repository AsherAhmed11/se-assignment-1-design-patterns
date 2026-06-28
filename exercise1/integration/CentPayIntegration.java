package integration;

import core.PaymentService;
import external.CentPayService;

public class CentPayIntegration implements PaymentService {
    private CentPayService service = new CentPayService();

    @Override
    public boolean pay(double amount) {
        long cents = Math.round(amount * 100);
        service.processCents(cents);
        return true;
    }
}
