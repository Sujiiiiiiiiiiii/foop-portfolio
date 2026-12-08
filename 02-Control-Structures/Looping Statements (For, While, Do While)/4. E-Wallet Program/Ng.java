import java.util.Scanner;

public class Ng{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        
        double balance = in.nextDouble();
        int choice = 0;
        
        while (choice != 4){
            choice = in.nextInt();
            
            if (choice == 1){
                double amount = in.nextDouble();
                balance += amount;
                System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", amount, balance);
            } else if (choice == 2){
                double amount = in.nextDouble();
                if (balance >= amount) {
                    balance -= amount;
                    System.out.printf("Payment: P%.2f | Balance: P%.2f%n", amount, balance);
                } else {
                    System.out.println("Payment declined. Not enough balance.");
                }
            } else if (choice == 3) {
                System.out.printf("Balance: P%.2f%n", balance);
            } else if (choice == 4) {
                System.out.println("Thank you!");
                System.out.printf("Final Balance: P%.2f%n", balance);
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}