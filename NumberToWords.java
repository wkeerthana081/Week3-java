import java.util.Scanner;
public class NumberToWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] ones = {
            "", "One", "Two", "Three", "Four",
            "Five", "Six", "Seven", "Eight", "Nine"
        };
        String[] teens = {
            "Ten", "Eleven", "Twelve", "Thirteen",
            "Fourteen", "Fifteen", "Sixteen",
            "Seventeen", "Eighteen", "Nineteen"
        };
        String[] tens = {
            "", "", "Twenty", "Thirty", "Forty",
            "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
        };
        System.out.print("Enter a three-digit number: ");
        int n = sc.nextInt();
        if (n < 100 || n > 999) {
            System.out.println("Invalid number");
        } else {
            int hundred = n / 100;
            int remainder = n % 100;
            System.out.print(ones[hundred] + " Hundred ");
            if (remainder >= 10 && remainder <= 19) {
                System.out.println(teens[remainder - 10]);
            } else {
                System.out.println(
                    tens[remainder / 10] + " " +
                    ones[remainder % 10]
                );
            }
        }

        sc.close();
    }
}
