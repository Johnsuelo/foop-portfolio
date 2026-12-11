import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        double price = input.nextDouble();
        int stock = input.nextInt();
        
        CoopItem item1 = new CoopItem(name, price, stock);
        
        item1.showInfo();
        double newPrice = input.nextDouble();
        item1.setPrice(newPrice);
        System.out.println("After price update:");
        item1.showInfo();
    }
}