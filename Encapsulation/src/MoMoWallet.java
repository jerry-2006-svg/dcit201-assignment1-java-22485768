public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public constant static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin){
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits and start with 0");
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;

    }
    public boolean deposit(double amount){
        if (amount <= 0){
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount, String pin){
        if (!this.pin.equals(pin) || amount <= 0 || amount > balance || (withdrawnToday + amount) > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        return true;
    }

}
