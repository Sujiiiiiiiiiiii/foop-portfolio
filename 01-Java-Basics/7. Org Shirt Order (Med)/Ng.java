import java.util.Scanner;

public class Ng{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        
        int shirts = in.nextInt();
        in.nextLine();
        
        String name = in.nextLine();
        
        String s = in.nextLine();
        
        double cash = in.nextDouble();
        
        char size = s.charAt(0);
        
        int packsOf5 = shirts / 5;
        
        int looseShirts = shirts % 5;
        
        double shirtPrize = 285.00;
        
        double totalCosts = shirts * shirtPrize;
        
        double balance = totalCosts - cash;
        
        double p = (cash/totalCosts) * 100;
        int percent = (int) p;
        
        boolean fullyPaid = cash >= totalCosts;
        
        System.out.printf("Buyer: %s%nSize: %c%nShirts: %d%nPacks of 5: %d%nLoose Shirts: %d%nTotal Cost: P%.2f%nAmount Paid: P%.2f%nBalance: P%.2f%nPercent Paid: %d%% %nFully Paid: %b", name, size, shirts, packsOf5, looseShirts, totalCosts, cash, balance, percent, fullyPaid);
    }
}