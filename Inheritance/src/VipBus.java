/* Oberko Jerry
22485768
Question 2: Inheritance
 */
public class VipBus extends IntercityBus{
    private boolean hasWifi;


    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi){
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km){
        double fare = super.calculateFare(km);
        if (hasWifi){
            fare *= 1.5;
        }

        return fare;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + "| Has Wifi: " + (hasWifi);
    }
}
