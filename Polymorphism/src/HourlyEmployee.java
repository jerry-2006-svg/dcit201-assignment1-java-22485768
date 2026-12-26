public class HourlyEmployee extends Employee{
    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffID, double hourlyRate, double hoursWorked){
        super(name, staffID, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked(){
        return hoursWorked;
    }

    @Override
    public double calculatePay(){
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }
        return 160 * hourlyRate + (hoursWorked - 160) * hourlyRate * 1.5;

    }

    @Override
    public String getRole(){
        return "Hourly";
    }
}
