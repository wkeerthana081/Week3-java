import java.util.Scanner;

public class finalBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter price of first product:");
        int p1 = sc.nextInt();
        System.out.println("Enter quantity of first product:");
        int q1 = sc.nextInt();
        System.out.println("Enter price of second product:");
        int p2 = sc.nextInt();
        System.out.println("Enter quantity of second product:");
        int q2 = sc.nextInt();
        System.out.println("Enter price of third product:");
        int p3 = sc.nextInt();
        System.out.println("Enter quantity of third product:");
        int q3 = sc.nextInt();
        System.out.println("Enter price of fourth product:");
        int p4 = sc.nextInt();
        System.out.println("Enter quantity of fourth product:");
        int q4 = sc.nextInt();
        System.out.println("Enter price of fifth product:");
        int p5 = sc.nextInt();
        System.out.println("Enter quantity of fifth product:");
        int q5 = sc.nextInt();
        int subTotal = (p1*q1) + (p2*q2) +(p3*q3) + (p4*q4) + (p5*q5);
        System.out.println("Subtotal: " + subTotal);
        double GST = (subTotal * 18) / 100.0;
        System.out.println("GST Amount: " + GST);
        double discount = 0;
        if (subTotal > 3000) {
            discount = (subTotal * 5) / 100.0;
            System.out.println("Discount Amount: " + discount);
        }
        else {
            System.out.println("To get discount, buy for more than 3000!");
        }

        double finalBillAmt = subTotal + GST - discount;
        System.out.println("Final Bill: " + finalBillAmt);
        sc.close();
    }
}
