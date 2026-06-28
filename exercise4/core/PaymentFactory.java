package core;

import integration.LegacyPayIntegration;
import integration.GlobalPayIntegration;

public class PaymentFactory {
    public static PaymentService create(String provider) {
        return switch (provider) {
            case "legacy" -> new LegacyPayIntegration();
            case "global" -> new GlobalPayIntegration("EUR");
            default -> throw new IllegalArgumentException("Unknown payment provider: " + provider);
        };
    }
}
