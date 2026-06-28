package integration;

import core.PaymentService;
import external.MockPayService;

public class MockPayIntegration implements PaymentService {
    private MockPayService service = new MockPayService();

    @Override
    public boolean pay(double amount) {
        return service.simulate(amount);
    }
}
