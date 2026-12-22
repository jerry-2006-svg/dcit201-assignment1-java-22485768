public class WalletTest{
    public static void main(String[] args){
        MoMoWallet wallet1 =  new MoMoWallet("Jerry Oberko", "0242152690", "2424");
        MoMoWallet wallet2 =  new MoMoWallet("Faphaly", "0245678901", "1234");

        boolean validDeposit = wallet2.deposit(500);
        boolean invalidDeposit = wallet1.deposit(-12);

        boolean validWithdrawal = wallet2.withdraw(200, "1234");
        boolean invalidWithdrawal = wallet1.withdraw(10, "1235");
    }
}