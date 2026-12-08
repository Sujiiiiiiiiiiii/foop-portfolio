import java.util.Scanner;

public class Ng{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        
        double minimumFare = 13.00;
        
        char passenger = in.next().charAt(0);
        
        double fare;
        
        if (passenger == 'S') {
            fare = minimumFare - (minimumFare * 0.2);
            System.out.println("Passenger: Student");
        } else if (passenger == 'C') {
            fare = minimumFare - (minimumFare * 0.2);
            System.out.println("Passenger: Senior Citizen");
        } else if (passenger == 'P') {
            fare = minimumFare - (minimumFare * 0.2);
            System.out.println("Passenger: PWD");
        } else {
            fare = minimumFare;
            System.out.println("Passenger: Regular");
        }
        
        System.out.printf("Fare: P%.2f", fare);
        
        in.close();
    }
}