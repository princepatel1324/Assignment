package structural.adapter;

import utils.SimpleLogger;

// Adapter (Makes the Adaptee compatible with the Target interface)
public class PaymentAdapter implements ModernPaymentProcessor {
    private final LegacyPaymentGateway legacyGateway;
    private final SimpleLogger logger = SimpleLogger.getInstance();

    public PaymentAdapter(LegacyPaymentGateway legacyGateway) {
        this.legacyGateway = legacyGateway;
    }

    @Override
    public void pay(double amount) {
        // Adaptation: Convert double to float and call the legacy method
        logger.log("Adapter: Converting double amount to float for legacy call.");
        float legacyAmount = (float) amount;
        legacyGateway.executeTransaction(legacyAmount);
        logger.log("Adapter: Transaction initiated.");
    }

    @Override
    public void checkStatus(String transactionId) {
        // Adaptation: Map 'transactionId' to 'refId' and call the legacy method
        logger.log("Adapter: Mapping transaction ID to ref ID for status check.");
        String refId = "REF-" + transactionId.substring(4); // Example mapping logic
        legacyGateway.queryTransactionState(refId);
    }
}