// Name: Kofi Antwi Adomako-Nyantakyi, ID: 22488308, Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");

        System.out.println("Valid deposit of 8000: " + ama.deposit(8000));
        System.out.println("Invalid deposit of -50: " + ama.deposit(-50));
        System.out.println("Deposit of 0: " + ama.deposit(0));
        System.out.println("Withdraw with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 1000 to Kofi: " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Kofi withdraws more than balance: " + kofi.withdraw(2000, "4321"));
        // Ama has used 1500 of the limit and still has 6500
        System.out.println("Withdraw 4000 (breaks daily limit): " + ama.withdraw(4000, "1234"));
        System.out.println("Change PIN, wrong old PIN: " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN, bad new PIN: " + ama.changePin("1234", "56"));
        System.out.println("Change PIN correctly: " + ama.changePin("1234", "5678"));
        System.out.println("Old PIN after change: " + ama.withdraw(10, "1234"));
        System.out.println("New PIN after change: " + ama.withdraw(10, "5678"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad Pin", "0241234567", "12ab");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println("Kofi's transactions: " + kofi.getTransactionCount());
        System.out.println(ama);
        System.out.println(kofi);
    }
}