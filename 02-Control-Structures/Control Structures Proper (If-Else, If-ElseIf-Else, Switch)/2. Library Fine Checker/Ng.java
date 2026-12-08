import java.util.Scanner;

public class Ng{
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        
        String name = in.nextLine();
        
        char book = in.next().charAt(0);
        in.nextLine();
        
        int days = in.nextInt();
        
        double ratePerDay;
        
        if (book == 'R') {
            ratePerDay = 20.00;
        } else if (book == 'F') {
            ratePerDay = 10.00;
        } else {
            ratePerDay = 5.00;
        }
        
        double fine = days * ratePerDay;
        
        String borrow;
        
        if (fine >= 100.00) {
            borrow = "Suspended";
        } else {
            borrow = "Allowed";
        }
        
        System.out.printf("Borrower: %s%nDays Overdue: %d%nFine: P%.2f%nBorrowing: %s%n", name, days, fine, borrow);
        
        in.close();
    }
}