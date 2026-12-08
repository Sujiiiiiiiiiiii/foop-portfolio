import java.util.Scanner;

public class Ng{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        
        System.out.print("How many grades will you input? ");
        int inputGrades = in.nextInt();
        int[] gradeBoxes = new int[inputGrades];
        
        int pass = 0;
        int fail = 0;
        
        for (int grades = 0; grades < inputGrades; grades++){
            label();
            System.out.print((grades + 1) + ": ");
            gradeBoxes[grades] = in.nextInt();
            
            if (gradeBoxes[grades] >= 75){
                pass++;
            } else {
                fail++;
            }
        }
        
        System.out.printf("Results:%nPass: %d%nFail: %d", pass, fail);
    }
    
    
    public static void label(){
        System.out.print("Enter grade ");
    }
}