public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Ama Mensah", "S001", 4500),
                new HourlyEmployee("Kofi Boateng", "H002", 20, 170),
                new CommissionEmployee("Esi Owusu", "C003", 2000, 30000, 0.05),
                new Intern("Yaw Asante", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee chosen = staff[2];
        System.out.printf("Default bonus for %s: GHS %.2f%n", chosen.getName(), Payroll.calculateBonus(chosen));
        System.out.printf("15%% bonus for %s: GHS %.2f%n%n", chosen.getName(), Payroll.calculateBonus(chosen, 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}