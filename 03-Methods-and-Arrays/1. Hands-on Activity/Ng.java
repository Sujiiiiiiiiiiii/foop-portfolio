import java.util.Scanner;

public class Ng{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        int[] number = new int[5]; // declare the array and make the length
        
        
        for(int no = 0; no < number.length; no++){
            number[no] = in.nextInt(); 
        }
        
        System.out.println("Your favorite numbers are:");
        
        for (int no = 0; no < number.length; no++){
            label();
            System.out.printf("%d: %d%n", no + 1, number[no]);
        }    
    }
    
    public static void label(){
        System.out.print("Number ");
    }
}