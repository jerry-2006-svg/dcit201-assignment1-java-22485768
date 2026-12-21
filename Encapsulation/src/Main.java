public class Main {
  public static void main(String[] args){
    String phoneNumber = "0123456789";
    String MaskedphoneNumber = phoneNumber.substring(0,3) + "*".repeat(phoneNumber.length() - 6) + phoneNumber.substring(phoneNumber.length() - 3);
    System.out.println(MaskedphoneNumber);
  }
}