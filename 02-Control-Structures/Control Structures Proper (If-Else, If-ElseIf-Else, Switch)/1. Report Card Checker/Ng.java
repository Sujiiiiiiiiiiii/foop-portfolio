import java.util.Scanner;

public class Ng{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        
        String name = in.nextLine();
        
        int g = in.nextInt();
        
        int r = in.nextInt();
        
        int a = in.nextInt();
        
        int de = in.nextInt();
        
        double grade = (g + r + a + de) / 4.0;
        
        System.out.printf("Name: %s%nAverage: %.2f%n", name, grade);
        
        if (grade >= 90) {
            System.out.println("Descriptor: Outstanding");
        } else if (grade >= 85) {
            System.out.println("Descriptor: Very Satisfactory");
        } else if (grade >= 80) {
            System.out.println("Descriptor: Satisfactory");
        } else if (grade >= 75) {
            System.out.println("Descriptor: Fairly Satisfactory");
        } else {
            System.out.println("Descriptor: Did Not Meet Expectations");
        }
        
        if (grade >= 75) {
            System.out.println("Remarks: Passed");
        } else {
            System.out.println("Remarks: Failed");
        }
        
        if (grade >= 98) {
            System.out.println("Honor: With Highest Honors");
        } else if (grade >= 95) {
            System.out.println("Honor: With High Honors");
        } else if (grade >= 90) {
            System.out.println("Honor: With Honors");
        } else {
            System.out.println("Honor: None");
        }
        
        in.close();
    }
}