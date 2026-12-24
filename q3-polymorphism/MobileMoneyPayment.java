// Mordecai Eshun | 22445469 | Question 3

public class MobileMoneyPayment implements PaymentMethod {
    private final String phoneNumber;
    private double balance;

    public MobileMoneyPayment(String phoneNumber, double balance) {
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }

    @Override
    public String getProviderName() {
        return "MTN MoMo (" + phoneNumber + ")";
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    @Override
    public boolean refund(double amount, String referenceId) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }
}
