import java.util.Scanner;

public class SueloSamal{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String groupLeader = input.nextLine();
        int persons = input.nextInt();
        int travelTime = input.nextInt();
        double budget = input.nextDouble();
        
        double boatFare = (2*30.00f)*persons;
        double entranceFee = 150.00f*persons;
        
        final double cottageFee = 1500.00f;
        double total = (boatFare+entranceFee+cottageFee);
        double perPersons = total / persons;
        
        String bF = "Boat Fare";
        String eF = "Entrance Fee";
        String cF = "Cottage";
        String tT = "Total";
        String pP = "Per Person";
        
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.printf("Leader:%s%n", groupLeader);
        System.out.printf("Group Size: %d%n", persons);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", bF, boatFare);
        System.out.printf("%-14s%12.2f%n", eF, entranceFee);
        System.out.printf("%-14s%12.2f%n", cF, cottageFee);
        System.out.printf("%-14s%12.2f%n", tT, total);
        System.out.printf("%-14s%12.2f%n", pP, perPersons);
        System.out.printf("Travel Time: %d hr %d min%n", travelTime/60, travelTime%60);
        System.out.printf("Within Budget: %b", perPersons <= budget);
    }
}