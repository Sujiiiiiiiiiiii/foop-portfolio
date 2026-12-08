import java.util.Scanner;

public class Ng{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in); // declare scanner
        
        // initialization of FINAL Values
        final int TURON_PIECES_PER_DAY = 120; 
        final double TURON_AMOUNT = 15.00;
        
        int days = in.nextInt(); 
        
        // initialization of values to use in the loop
        
        int total = 0;
        int soldOutDays = 0;
        
        // loop
        for (int day = 1; day <= days; day++) {
            int pieces = in.nextInt();
            System.out.println("Day " + day + ": " + pieces + " pieces");
            total += pieces;
            
            // if statements if applicable
            if (pieces >= TURON_PIECES_PER_DAY) {
                soldOutDays++;
            }
        }
        
        // computation of values
        double sales = total * TURON_AMOUNT;
        double averagePieces = (double) total / days;
        
        System.out.printf("Total Pieces: %d%nTotal Sales: P%.2f%nAverage per Day: %.2f%nSold-Out Days: %d", total, sales, averagePieces, soldOutDays);
        
        in.close();
    }
}