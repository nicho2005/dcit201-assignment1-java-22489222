/*
 * Name: [AMOAH NICHOLAS]
 * Student ID: [22488222D]
 * Question 3: Polymorphism - Test Program
 */

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "E001", 4000.0),
            new HourlyEmployee("Kofi Boateng", "E002", 25.0, 180.0),
            new CommissionEmployee("Yaw Asante", "E003", 2000.0, 50000.0, 0.05),
            new Intern("Esi Owusu", "E004")
        };

        System.out.println("=== Staff ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("\nTotal payroll: GHS "
                + String.format("%.2f", Payroll.totalPayroll(staff)));

        System.out.println("\nBonus for " + staff[1].getName() + " (default 10%): GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff[1])));
        System.out.println("Bonus for " + staff[1].getName() + " (15%): GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff[1], 15.0)));

        System.out.println("\n=== Descriptions ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}