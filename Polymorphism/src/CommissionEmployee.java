public class CommissionEmployee extends Employee{

    private final double SalesTotal;
    private final double commissionRate;


    public CommissionEmployee(String name, String staffID, double monthlySalary, double SalesTotal, double commissionRate){
        super(name, staffID, monthlySalary);
        this.SalesTotal = SalesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return SalesTotal;
    }

    @Override
    public double calculatePay(){
        return super.calculatePay() + SalesTotal * commissionRate;
    }

    @Override
    public String getRole(){
        return "Commission";
    }
}
