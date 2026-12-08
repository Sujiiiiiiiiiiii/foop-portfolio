import java.util.Scanner;

public class Ng{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        
        String name = in.nextLine();
        
        int grSize = in.nextInt();
        
        int totalMin = in.nextInt();
        
        double budget = in.nextDouble();
        
        double boatFare = (grSize * 30.00) * 2;
        
        double entranceFee = (grSize * 150.00);
        
        double cottage = 1500.00;
        
        double total = boatFare + entranceFee + cottage;
        
        double perPerson = total / grSize;
        
        int hour = totalMin / 60;
        
        int min = totalMin % 60;
        
        boolean exactBudget = budget >= perPerson;
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.printf("Leader: %s%nGroup Size: %d%n", name, grSize);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", boatFare);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", entranceFee);
        System.out.printf("%-14s%12.2f%n", "Cottage", cottage);
        System.out.printf("%-14s%12.2f%n", "Total", total);
        System.out.printf("%-14s%12.2f%n", "Per Person", perPerson);
        System.out.printf("%-14s%12s%n", "Travel Time:", hour + " hr "+ min + " min");
        System.out.printf("%-14s%12b%n", "Within Budget:", exactBudget);
    }
}