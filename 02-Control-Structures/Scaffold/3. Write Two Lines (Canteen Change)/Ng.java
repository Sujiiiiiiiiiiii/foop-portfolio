import java.util.Scanner;

public class Ng{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        
        double mealPrice = in.nextDouble();
        
        double quantity = in.nextDouble();
        
        double cash = in.nextDouble();
        
        double total = mealPrice * quantity;
        
        double change = cash - total;
        
        System.out.printf("Total: P%.2f%nCash: P%.2f%nChange: P%.2f", total, cash, change);
    }
}