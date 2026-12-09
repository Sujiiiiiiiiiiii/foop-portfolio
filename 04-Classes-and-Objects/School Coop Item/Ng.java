import java.util.Scanner;

public class Ng{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        
        String name = in.nextLine();
        double price = in.nextDouble();
        in.nextLine();
        int stock = in.nextInt();
        in.nextLine();
        double newPrice = in.nextDouble();
        
        CoopItem item1 = new CoopItem(name, price, stock);
        item1.showInfo();
        item1.setPrice(newPrice);
        System.out.println("After price update:");
        item1.showInfo();
    }
}