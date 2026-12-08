import java.util.Scanner;

public class Ng{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);

        String n = in.nextLine();
        
        double cash = in.nextDouble();
        
        double daily = cash / 5;
        
        System.out.printf("Name: %s%nWeekly Allowance: P%.2f%nDaily Allowance: P%.2f", n, cash, daily);
    }
}