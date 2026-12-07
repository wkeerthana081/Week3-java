import java.util.Scanner;

public class Insurance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vehicle type (bike/car/truck): ");
        String type = sc.next().toLowerCase();

        System.out.print("Enter vehicle age: ");
        int age = sc.nextInt();

        System.out.print("Enter engine capacity (CC): ");
        int cc = sc.nextInt();

        double premium = 0;

        if (type.equals("bike")) {
            premium = 2000;
        } 
        else if (type.equals("car")) {
            premium = 5000;
        } 
        else if (type.equals("truck")) {
            premium = 8000;
        } 
        else {
            System.out.println("Invalid vehicle type");
            sc.close();
            return;
        }

        if (age > 10) {
            premium = premium + (premium * 0.20);
        } 
        else if (age >= 5) {
            premium = premium + (premium * 0.10);
        }

        if (cc > 1500) {
            premium = premium + 2000;
        }

        System.out.println("Insurance Premium: Rs." + premium);

        sc.close();
    }
}
