import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter passenger age: ");
        int age = sc.nextInt();
        System.out.print("Enter distance in km: ");
        double distance = sc.nextDouble();
        System.out.print("Enter class (Sleeper/AC/General): ");
        String travelClass = sc.next();

        double rate, fare;

        if (age <= 0 || distance <= 0) {
            System.out.println("Invalid age or distance");
        }
        else {
            switch (travelClass.toLowerCase()) {
                case "sleeper":
                    rate = 1.5;
                    break;

                case "ac":
                    rate = 3.0;
                    break;

                case "general":
                    rate = 1.0;
                    break;

                default:
                    System.out.println("Invalid class");
                    sc.close();
                    return;
            }
            fare = distance * rate;
            if (age < 5) {
                fare = 0;
            }
            else if (age <= 12) {
                fare = fare * 0.5;
            }
            else if (age >= 60) {
                fare = fare * 0.7;
            }
            System.out.println("Passenger Age: " + age);
            System.out.println("Distance: " + distance + " km");
            System.out.println("Travel Class: " + travelClass);
            System.out.println("Ticket Fare: Rs." + fare);
        }

        sc.close();
    }
}
