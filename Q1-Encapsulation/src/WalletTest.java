
/* Oberko Jerry
22485768
Question 1: Encapsulation
 */
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0201654321", "5678");

        System.out.println("Valid deposit of 8000: " + ama.deposit(8000));
        System.out.println("Invalid deposit of -50: " + ama.deposit(-50));
        System.out.println("Deposit of 500 for Kofi: " + kofi.deposit(500));

        System.out.println("Withdrawal with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdrawal of 1000: " + ama.withdraw(1000, "1234"));

        System.out.println("Transfer of 800 from Ama to Kofi: " + ama.transfer(kofi, 800, "1234"));

        System.out.println("Withdrawal larger than balance: " + kofi.withdraw(2000, "5678"));
        System.out.println("Withdrawal breaking daily limit: " + ama.withdraw(4000, "1234"));

        System.out.println("PIN change: " + ama.changePin("1234", "4321"));
        System.out.println("Withdrawal with old PIN: " + ama.withdraw(100, "1234"));

        try {
            new MoMoWallet("Yaw Owusu", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kofi);
    }
}