package structural.adapter;

// Target Interface (What the client expects to use)
public interface ModernPaymentProcessor {
    void pay(double amount);
    void checkStatus(String transactionId);
}