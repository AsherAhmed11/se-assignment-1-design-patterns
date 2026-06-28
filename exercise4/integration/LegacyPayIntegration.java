package integration;

import core.PaymentService;
import external.LegacyPayService;

public class LegacyPayIntegration implements PaymentService {
    private LegacyPayService legacyService = new LegacyPayService();

    @Override
    public boolean pay(double amount) {
        legacyService.makePayment(amount);
        return true;
    }
}
