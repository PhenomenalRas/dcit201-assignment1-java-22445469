// Mordecai Eshun | 22445469 | Question 1

public class WalletTest {
    public static void main(String[] args) {
        System.out.println("=== Creating Wallets ===");
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0559876543", "4321");
        System.out.println("Created: " + ama);
        System.out.println("Created: " + kofi);

        System.out.println("\n=== Invalid Phone Number Test ===");
        try {
            new MoMoWallet("Invalid User", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        System.out.println("\n=== Deposit Tests ===");
        System.out.println("Valid deposit (6000.00): " + ama.deposit(6000.00));
        System.out.println("Invalid deposit (-100.00): " + ama.deposit(-100.00));
        System.out.println("Invalid deposit (0.00): " + ama.deposit(0.00));

        System.out.println("\n=== Withdrawal Tests ===");
        System.out.println("Withdraw with wrong PIN: " + ama.withdraw(100.00, "9999"));
        System.out.println("Valid withdraw (500.00): " + ama.withdraw(500.00, "1234"));
        System.out.println("Withdraw larger than balance (10000.00): " + ama.withdraw(10000.00, "1234"));

        System.out.println("\n=== Transfer Tests ===");
        System.out.println("Transfer 1000.00 from Ama to Kofi: " + ama.transfer(kofi, 1000.00, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 50.00, "1234"));
        System.out.println("Transfer to self: " + ama.transfer(ama, 50.00, "1234"));

        System.out.println("\n=== Daily Limit Test ===");
        // Already withdrawn/transferred 1500.00 today; limit is 5000.00
        System.out.println("Withdraw 4000.00 (exceeds daily limit): " + ama.withdraw(4000.00, "1234"));
        System.out.println("Withdraw 3500.00 (hits exact daily limit): " + ama.withdraw(3500.00, "1234"));
        System.out.println("Withdraw 1.00 (over daily limit): " + ama.withdraw(1.00, "1234"));

        System.out.println("\n=== PIN Change Tests ===");
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN with invalid new PIN: " + ama.changePin("1234", "12a4"));
        System.out.println("Valid PIN change (1234 -> 5678): " + ama.changePin("1234", "5678"));

        System.out.println("\n=== Final Wallet States ===");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kofi + " | Transactions: " + kofi.getTransactionCount());
    }
}