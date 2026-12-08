import java.util.Scanner;

public class Ng{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        
        String n = in.nextLine();
        
        double w = in.nextDouble();
        
        double height = in.nextDouble();
        
        double h = height/100;
        
        double bmi = w/(h * h);
        
        final double LOWEST_NORMAL = 18.5;
        final double OVERWEIGHT = 25.0;
        
        boolean normal = bmi >= LOWEST_NORMAL && bmi < OVERWEIGHT;
        
        System.out.printf("Name: %s%nWeight: %.2f kg%nHeight: %.2f m%nBMI: %.2f%nNormal BMI: %b", n, w, h, bmi, normal);
    }
}