import java.util.Scanner;
public class EmailValidation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String email = sc.nextLine();

        int at = email.indexOf('@');
        int dot = email.lastIndexOf('.');

        if (email.contains(" ")) {
            System.out.println("Invalid Email");
        }
        else if (at <= 0 || at != email.lastIndexOf('@')) {
            System.out.println("Invalid Email");
        }
        else if (dot <= at + 1 || dot == email.length() - 1) {
            System.out.println("Invalid Email");
        }
        else if (email.substring(at + 1, dot).isEmpty()) {
            System.out.println("Invalid Email");
        }
        else {
            System.out.println("Valid Email");
        }

        sc.close();
    }
}
