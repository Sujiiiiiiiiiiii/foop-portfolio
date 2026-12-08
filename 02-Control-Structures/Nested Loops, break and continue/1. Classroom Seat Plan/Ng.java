import java.util.Scanner;

public class Ng{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        
        int rows = in.nextInt();
        
        int columns = in.nextInt();
        
        int seat = 1;
        
        for (int row = 1; row <= rows; row++){
            System.out.print("Row: " + row + ":");
            for (int column = 1; column <= columns; column++){
                System.out.printf("%4d", seat);
                seat++;
            }
            System.out.println();
        }
        
        System.out.printf("Total Seats: %d", (seat - 1));
    }
}