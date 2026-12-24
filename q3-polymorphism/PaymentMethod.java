// Mordecai Eshun | 22445469 | Question 3

public interface PaymentMethod {
    String getProviderName();
    boolean pay(double amount);
    boolean refund(double amount, String referenceId);
}
