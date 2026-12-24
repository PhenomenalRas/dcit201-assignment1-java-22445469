// Mordecai Eshun | 22445469 | Question 3

public class PaymentProcessor {
    public boolean checkout(PaymentMethod method, double amount) {
        boolean ok = method.pay(amount);
        System.out.printf("[%s] Pay GHS %.2f -> %s%n",
            method.getProviderName(), amount, ok ? "APPROVED" : "DECLINED");
        return ok;
    }

    public boolean issueRefund(PaymentMethod method, double amount, String ref) {
        boolean ok = method.refund(amount, ref);
        System.out.printf("[%s] Refund GHS %.2f (%s) -> %s%n",
            method.getProviderName(), amount, ref, ok ? "COMPLETED" : "FAILED");
        return ok;
    }
}
