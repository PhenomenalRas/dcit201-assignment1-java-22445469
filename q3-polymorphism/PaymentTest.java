// Mordecai Eshun | 22445469 | Question 3

public class PaymentTest {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();

        PaymentMethod[] methods = {
            new MobileMoneyPayment("0244000000", 250.00),
            new CardPayment("4111-XXXX-1111", 500.00),
            new BankTransferPayment("GCB", "1010002244", 1000.00)
        };

        for (PaymentMethod method : methods) {
            processor.checkout(method, 120.00);
            processor.issueRefund(method, 30.00, "REF-22445469");
        }
    }
}
