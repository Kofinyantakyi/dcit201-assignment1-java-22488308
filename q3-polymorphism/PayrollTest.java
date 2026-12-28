// Name: Kofi Antwi Adomako-Nyantakyi, ID: 22488308, Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Abena Owusu", "S001", 4000),
                new HourlyEmployee("Yaw Asante", "S002", 20, 170),
                new CommissionEmployee("Efua Addo", "S003", 1500, 20000, 0.05),
                new Intern("Kwame Tetteh", "S004")
        };
        for (Employee e : staff) {
            System.out.println(e);
        }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Bonus (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus (15%%): GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}