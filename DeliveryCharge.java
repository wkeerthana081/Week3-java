import java.util.Scanner;

public class DeliveryCharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter order amount: ");
        double amount = sc.nextDouble();
        System.out.print("Enter delivery distance: ");
        double distance = sc.nextDouble();
        System.out.print("Are you a member (true/false): ");
        boolean member = sc.nextBoolean();
        double charge = 0;

        if (member || amount >= 1000) {
            charge = 0;
        } 
        else if (distance <= 5) {
            charge = 30;
        } 
        else if (distance <= 10) {
            charge = 50;
        } 
        else {
            charge = 80;
        }

        System.out.println("Delivery Charge: Rs." + charge);
        System.out.println("Total Amount: Rs." + (amount + charge));

        sc.close();
    }
}
