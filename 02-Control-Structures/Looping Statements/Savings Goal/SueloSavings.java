import java.util.Scanner;

public class SueloSavings{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String item;
        double price, savings, totalSaved = 0, extraMoney;
        int weeks = 0;
        
        item = input.nextLine();
        price = input.nextDouble();
        savings = input.nextDouble();
        
        while (totalSaved < price) {
            weeks++;
            totalSaved = totalSaved + savings;
            
            System.out.printf("Week %d: P%.2f%n", weeks, totalSaved);
        }
        
        extraMoney = totalSaved - price;
        
        System.out.println("Item: " + item);
        System.out.println("Weeks Needed: " + weeks);
        System.out.printf("Extra Money: P%.2f%n", extraMoney);
    }
}