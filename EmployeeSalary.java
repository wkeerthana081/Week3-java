import java.util.Scanner;
public class EmployeeSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter monthly salary:");
        double salary = sc.nextDouble();
        System.out.println("Enter total working days:");
        int workingDays = sc.nextInt();
        System.out.println("Enter actual days attended:");
        int attendedDays = sc.nextInt();
        double dailySalary = salary / workingDays;
        double payableSalary = dailySalary * attendedDays;
        System.out.println("Daily Salary: " + dailySalary);
        System.out.println("Payable Salary: " + payableSalary);
        sc.close();
    }
}
