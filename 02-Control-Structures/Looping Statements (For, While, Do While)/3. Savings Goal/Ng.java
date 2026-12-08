import java.util.Scanner;

public class Ng{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        
        String wish = in.nextLine();
        double amountNeeded = in.nextDouble();
        double amountPerWeek = in.nextDouble();
        
        double total = 0;
        int weeksNeeded = 1;
        int week = 1;
        
        while (week <= weeksNeeded){
            total += amountPerWeek;
            if (total < amountNeeded) {
                weeksNeeded++;
            }
            System.out.printf("Week: %d: P%.2f%n", week, total);
            week++;
            
        } 
        
        double extraMoney = total - amountNeeded;
        
        System.out.printf("Item: %s%nWeeks Needed: %d%nExtra Money: P%.2f", wish, weeksNeeded, extraMoney);
    }
}