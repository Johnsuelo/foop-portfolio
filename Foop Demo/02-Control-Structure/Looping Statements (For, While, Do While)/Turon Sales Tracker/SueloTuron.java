import java.util.Scanner;

public class SueloTuron{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double TURON = 15.00;
        final int SOLD_PIECES = 120;
        
        int days = input.nextInt();
        
        int totalPieces = 0;
        int soldOutDays = 0;
        for (int day = 1; day <= days; day++){
            int pieces = input.nextInt();
            System.out.println("Day " + day + ": " + pieces + " pieces");
            totalPieces += pieces;
            if (pieces >= SOLD_PIECES){
                soldOutDays++;
            }
        }
        double sales = totalPieces * TURON;
        double average = (double) totalPieces / days;
        System.out.println("Total Pieces: " + totalPieces);
        System.out.printf("Total Sales: P%.2f%n", sales);
        System.out.printf("Average per Day: %.2f%n", average);
        System.out.println("Sold-Out Days: " + soldOutDays);
        
    }
}