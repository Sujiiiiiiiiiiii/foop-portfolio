import java.util.Scanner;

public class Ng{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        
        String exercise = in.nextLine();
        
        int sets = in.nextInt();
        
        int reps = in.nextInt();
        
        int totalReps = 0;
        
        System.out.println("Exercise: " + exercise);
        
        for (int set = 1; set <= sets; set++){
            System.out.print("Set " + set + ": ");
            for (int rep = 1; rep <= reps; rep++){
                totalReps++;
                System.out.print(rep + " ");
            }
            System.out.println();
        }
        
        System.out.println("Total Reps: " + totalReps);
    }
}