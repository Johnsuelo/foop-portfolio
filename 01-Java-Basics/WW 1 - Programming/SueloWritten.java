import java.util.Scanner;

public class SueloWritten{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int containers = input.nextInt();
        input.nextLine();
        String name = input.nextLine();
        double cash = input.nextDouble();
        
        final double price = 25.00;
        final double liters = 18.9;
        final int containersPer = 6;
        
        int waterDelivered = (int) (containers * liters);
        int fullTrips = containers / containersPer;
        int extraContainers = containers % containersPer;
        double totalCost = (double) containers * price;
        double change = (double) cash - totalCost;
        boolean exactPayment = cash == totalCost;
        
        System.out.printf("Customer: %s%n", name);
        System.out.printf("Containers: %d%n", containers);
        System.out.printf("Water Delivered: %d liters%n", waterDelivered);
        System.out.printf("Full Trips: %d%n", fullTrips);
        System.out.printf("Extra Containers: %d%n", extraContainers);
        System.out.printf("Total Cost: P%.2f%n", totalCost);
        System.out.printf("Cash: P%.2f%n", cash);
        System.out.printf("Change: P%.2f%n", change);
        System.out.printf("Exact Payment: %b%n", exactPayment);
    }
}