/*
 * Name: [AMOAH NICHOLAS]
 * Student ID: [22489222]
 * Question 1: Encapsulation - Test Program
 */

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0559876543", "5678");

        System.out.println("=== Valid deposit ===");
        System.out.println("Deposit 1200: " + ama.deposit(1200.0));

        System.out.println("\n=== Invalid deposit (0 or less) ===");
        System.out.println("Deposit -50: " + ama.deposit(-50.0));
        System.out.println("Deposit 0: " + ama.deposit(0.0));

        System.out.println("\n=== Withdrawal with wrong PIN ===");
        System.out.println("Withdraw 100 with wrong PIN: " + ama.withdraw(100.0, "9999"));

        System.out.println("\n=== Successful withdrawal ===");
        System.out.println("Withdraw 200 with correct PIN: " + ama.withdraw(200.0, "1234"));

        System.out.println("\n=== Transfer between wallets ===");
        System.out.println("Transfer 300 from Ama to Kofi: " + ama.transfer(kofi, 300.0, "1234"));

        System.out.println("\n=== Withdrawal larger than balance ===");
        System.out.println("Withdraw 5000 from Ama (balance " + ama.getBalance() + "): "
                + ama.withdraw(5000.0, "1234"));

        System.out.println("\n=== Withdrawal that breaks daily limit ===");
        // Ama has withdrawn 200 + 300 = 500 so far. Try to withdraw 4600 -> total 5100 > 5000
        System.out.println("Withdraw 4600 from Ama: " + ama.withdraw(4600.0, "1234"));

        System.out.println("\n=== PIN change ===");
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("0000", "4321"));
        System.out.println("Change PIN with invalid new PIN: " + ama.changePin("1234", "12"));
        System.out.println("Change PIN correctly: " + ama.changePin("1234", "4321"));
        System.out.println("Withdraw with new PIN: " + ama.withdraw(100.0, "4321"));

        System.out.println("\n=== Invalid phone number caught ===");
        try {
            new MoMoWallet("Bad Phone", "241234567", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\n=== Final wallets ===");
        System.out.println(ama);
        System.out.println(kofi);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kofi transactions: " + kofi.getTransactionCount());
    }
}