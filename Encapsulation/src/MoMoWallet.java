public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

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
        transactionCount ++;
        return true;
    }

    public boolean withdraw(double amount, String pin){
        if (!this.pin.equals(pin) || amount <= 0 || amount > balance || (withdrawnToday + amount) > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount ++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        if (!withdraw(amount, pin)) {
            return false;
        }
        to.deposit(amount);
        transactionCount ++;
        return true;
    }

    public boolean changePin(String oldPin, String newPin){
        if (this.pin.equals(oldPin) || newPin.matches("\\d{4}")|| newPin == null){
            return false;
        }
        this.pin = newPin;

        return true;
    }


    public String getOwnerName(){
        return ownerName;
    }
    public String getPhoneNumber(){
        return phoneNumber;
    }
    public double getBalance() {
        return balance;
    }

    public int getTransactionCount(){
        return transactionCount;
    }
    public String getMaskedPhonenumber(){
        String MaskedphoneNumber = phoneNumber.substring(0,3) + "*".repeat(phoneNumber.length() - 6) + phoneNumber.substring(phoneNumber.length() - 3);
        return MaskedphoneNumber;
    }

    @Override
    public String toString(){
        return ownerName + "(" + phoneNumber.substring(0,3) + "*".repeat(phoneNumber.length() - 6) + phoneNumber.substring(phoneNumber.length() - 3) + ")" + "GHS: " + String.format("%.2f", balance);

    }
}


