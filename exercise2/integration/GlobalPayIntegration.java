package integration;

import core.PaymentService;
import external.GlobalPayService;

public class GlobalPayIntegration implements PaymentService {
    private GlobalPayService service = new GlobalPayService();
    private String currency;
    public GlobalPayIntegration() {
        this.currency = "USD";
    }
    public GlobalPayIntegration(String currency) {
        this.currency = currency;
    }

    @Override
    public boolean pay(double amount) {
        String result = service.executeTransaction(currency, amount);
        return "success".equals(result);
    }
}
