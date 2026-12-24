// Mordecai Eshun | 22445469 | Question 3

public class CardPayment implements PaymentMethod {
    private final String maskedPan;
    private final double creditLimit;
    private double usedCredit;

    public CardPayment(String maskedPan, double creditLimit) {
        this.maskedPan = maskedPan;
        this.creditLimit = creditLimit;
        this.usedCredit = 0.0;
    }

    @Override
    public String getProviderName() {
        return "Card (" + maskedPan + ")";
    }

    @Override
    public boolean pay(double amount) {
        if (amount <= 0 || usedCredit + amount > creditLimit) {
            return false;
        }
        usedCredit += amount;
        return true;
    }

    @Override
    public boolean refund(double amount, String referenceId) {
        if (amount <= 0) {
            return false;
        }
        usedCredit = Math.max(0.0, usedCredit - amount);
        return true;
    }
}
