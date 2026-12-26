public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee hourly) {
            return String.format("%s worked %.0f hours", e.getName(), hourly.getHoursWorked());
        }
        if (e instanceof CommissionEmployee seller) {
            return String.format("%s sold GHS %.2f", e.getName(), seller.getSalesTotal());
        }
        return e.getName() + " is on a fixed amount";
    }
}