// Name: Agumbillah Ted Sacksera | Student ID: 22472520 | Question 01

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Deposit 10000: " + ama.deposit(10000));
        System.out.println("Deposit -50: " + ama.deposit(-50));
        System.out.println("Withdraw with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 300 to Kofi: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("Kofi withdraws more than balance: " + kofi.withdraw(1000, "5678"));
        System.out.println("Ama breaks daily limit: " + ama.withdraw(4500, "1234"));
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("0000", "4321"));
        System.out.println("Change PIN to 3 digits: " + ama.changePin("1234", "999"));
        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));
        System.out.println("Old PIN after change: " + ama.withdraw(10, "1234"));

        try {
            new MoMoWallet("Esi", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Esi", "0551112222", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println(ama.getOwnerName() + " transactions: " + ama.getTransactionCount());
        System.out.println(kofi.getOwnerName() + " transactions: " + kofi.getTransactionCount());
        System.out.println(ama);
        System.out.println(kofi);
    }
}
