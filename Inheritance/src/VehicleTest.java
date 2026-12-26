/* Oberko Jerry
22485768
Question 2: Inheritance
 */

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 3.00, "Madina - Circle"),
                new Taxi("GT-5678-23", 10.00, true),
                new IntercityBus("AS-2468-22", 45, 20.00, "STC"),
                new VipBus("GW-1357-25", 30, 40.00, "VIP Jeoun", true)
        };


        double distance = 20;

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for %.0f km: GHS %.2f%n%n", distance, vehicle.calculateFare(distance));
        }
    }
}
