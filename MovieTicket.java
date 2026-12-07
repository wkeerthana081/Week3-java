import java.util.Scanner;
public class MovieTicket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Movie Types:");
        System.out.println("1. 2D");
        System.out.println("2. 3D");
        System.out.println("3. IMAX");
        System.out.print("Enter movie type: ");
        int movie = sc.nextInt();
        System.out.println("Seat Categories:");
        System.out.println("1. Silver");
        System.out.println("2. Gold");
        System.out.println("3. Platinum");
        System.out.print("Enter seat category: ");
        int seat = sc.nextInt();
        System.out.print("Enter number of tickets: ");
        int tickets = sc.nextInt();
        int price = 0;
        int extra = 0;
        switch (movie) {
            case 1:
                price = 150;
                break;

            case 2:
                price = 200;
                break;

            case 3:
                price = 300;
                break;

            default:
                System.out.println("Invalid movie type");
                sc.close();
                return;
        }

        switch (seat) {
            case 1:
                extra = 0;
                break;

            case 2:
                extra = 50;
                break;

            case 3:
                extra = 100;
                break;

            default:
                System.out.println("Invalid seat category");
                sc.close();
                return;
        }

        if (tickets > 0) {
            int total = (price + extra) * tickets;

            System.out.println("Total Ticket Cost: Rs." + total);
        } 
        else {
            System.out.println("Invalid number of tickets");
        }

        sc.close();
    }
}
