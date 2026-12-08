import java.util.Scanner;

public class Ng{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        
        String name = in.nextLine();
        
        int grade = in.nextInt();
        
        System.out.printf("Name: %s%nGrade: %d%n", name, grade);
        
        if (grade >= 75) {
            System.out.println("Remarks: Passed");
        } else {
            System.out.println("Remarks: Failed");
        }
    }
}