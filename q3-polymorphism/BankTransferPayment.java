// Mordecai Eshun | 22445469 | Question 3

public class BankTransferPayment implements PaymentMethod {
    private final String bankName;
    private final String accountNumber;
    private double balance;

    public BankTransferPayment(String bankName, String accountNumber, double balance) {
        this.bankName = bankName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    @Override
    public String getProviderName() {
        return bankName + " Transfer (" + accountNumber + ")";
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
