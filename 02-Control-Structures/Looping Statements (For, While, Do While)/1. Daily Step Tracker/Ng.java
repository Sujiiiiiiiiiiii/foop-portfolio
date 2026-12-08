import java.util.Scanner;

public class Ng{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        
        final int GOAL = 10000;
        
        int days = in.nextInt(); 
        
        int total = 0;
        int goalDays = 0;
        for (int day = 1; day <= days; day++) {
            int steps = in.nextInt(); 
            System.out.println("Day " + day + ": " + steps + " steps");
            total += steps; 
            if (steps >= GOAL) {
                goalDays++;
            }
        }
        
        double average = (double) total / days; 
        
        System.out.println("Total Steps: " + total);
        System.out.printf("Average Steps: %.2f%n", average);
        System.out.println("Days Goal Reached: " + goalDays);
        
        in.close();
    }
}