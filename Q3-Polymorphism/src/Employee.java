public class Employee{
    private String name;
    private String staffID;
    private double monthlySalary;

    public Employee (String name, String staffID, double monthlySalary){
        this.name = name;
        this.staffID = staffID;
        this.monthlySalary = monthlySalary;
    }

    public String getName(){
        return name;
    }

    public String getStaffID(){
        return staffID;
    }

    public double calculatePay(){
        return monthlySalary;
    }

    public String getRole(){
        return "Salaried";
    }

    @Override
    public String toString(){
        return "Staff ID"+ staffID+ "Name: " + name + "Role: " + getRole() + "Pay: " + calculatePay();
    }
}