package structural.adapter;

import utils.SimpleLogger;

// Adaptee (The existing, incompatible class)
public class LegacyPaymentGateway {
    private final SimpleLogger logger = SimpleLogger.getInstance();

    // Incompatible method names/signatures
    public void executeTransaction(float total) {
        logger.log("Legacy Gateway: Executing transaction for total amount: $" + String.format("%.2f", total));
        // ... complex legacy logic ...
    }

    public void queryTransactionState(String refId) {
        logger.log("Legacy Gateway: Checking state for reference ID: " + refId);
    }
}