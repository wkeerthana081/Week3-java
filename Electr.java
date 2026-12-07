
import java.util.Scanner;

public class Electr {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] units = new int[6];
        int total = 0;
        int highest = 0;
        int highestMonth = 0;

        for (int i = 0; i < 6; i++) {
            System.out.print("Enter units for month " + (i + 1) + ": ");
            units[i] = sc.nextInt();

            if (units[i] < 0) {
                System.out.println("Invalid units");
                sc.close();
                return;
            }

            total += units[i];

            if (units[i] > highest) {
                highest = units[i];
                highestMonth = i + 1;
            }
        }

        double average = total / 6.0;

        System.out.println("\nTotal Consumption: " + total + " units");
        System.out.println("Average Consumption: " + average + " units");
        System.out.println("Highest Consumption: " + highest + " units");
        System.out.println("Highest Consumption Month: " + highestMonth);

        sc.close();
    }
}
