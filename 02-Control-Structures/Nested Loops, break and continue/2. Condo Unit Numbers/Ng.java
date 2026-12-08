import java.util.Scanner;

public class Ng{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        
        int floor1 = in.nextInt();
        
        int floor2 = in.nextInt();
        
        int units = in.nextInt();
        
        int totalUnits = 0;
        
        for (int floor = floor1; floor <= floor2; floor++){
            if (floor == 13) {
                continue;
            }
            System.out.print("Floor " + floor + ":");
            for (int unit = 1; unit <= units; unit++){
                System.out.print(" " + (floor * 100 + unit));
                totalUnits++; 
            }
            System.out.println();
        }
        
        System.out.printf("Total Units: %d", totalUnits);
    }
}