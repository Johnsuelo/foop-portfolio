import java.util.Scanner;

public class SueloCanteen{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        double price = input.nextDouble();
        input.nextLine();
        int quantity = input.nextInt();
        double cashGiven = input.nextDouble();
        
        double total = (double) price * quantity;
        
        System.out.printf("Total: P%.2f%n", total);
        System.out.printf("Cash: P%.2f%n", cashGiven);
        System.out.printf("Change: P%.2f%n", cashGiven - total);
    }
}