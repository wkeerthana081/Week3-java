import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance, amount;
        double minimumBalance = 1000;
        System.out.print("Enter account balance: ");
        balance = sc.nextDouble();
        System.out.print("Enter withdrawal amount: ");
        amount = sc.nextDouble();
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        }
        else if (balance < minimumBalance) {
            System.out.println("Minimum balance not maintained");
        }
        else if (amount > balance - minimumBalance) {
            System.out.println("Insufficient funds or minimum balance violation");
        }
        else {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
            System.out.println("Remaining balance: " + balance);
        }
        sc.close();
    }
}
