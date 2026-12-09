public class CoopItem{
    
    private String itemName;
    private double price;
    private int stock;
    
    public CoopItem(){
    }
    
    public CoopItem(String itemName, double price, int stock){
        this.itemName = itemName;
        setPrice(price);
        this.stock = stock;
    }
    
    public String getName(){
        return itemName;
    }
    
    public double getPrice(){
        return price;
    }
    
    public int getStock(){
        return stock;
    }
    
    public void setName(String itemName){
        this.itemName = itemName;
    }
    
    public void setPrice(double price){
        if (price > 0){
            this.price = price;
        } 
    }
    
    public void setStock(int stock){
        this.stock = stock;
    }
    
    public void showInfo(){
        System.out.println("Item: " + itemName);
        System.out.printf("Price: P%.2f%n", price);
        System.out.println("Stock: " + stock);
    }
}