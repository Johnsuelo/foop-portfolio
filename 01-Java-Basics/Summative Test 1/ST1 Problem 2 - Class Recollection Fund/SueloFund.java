import java.util.Scanner;

public class SueloFund{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        final double FEE = 350.00;
        
        int students = input.nextInt();
        
        int fullyPaid = 0;
        int partial = 0;
        int unpaid = 0;
        
        double totalCollected = 0.00;
        
        for (int i = 1; i <= students; i++) {
            double amount = input.nextDouble();
            
            if (amount < 0) {
                System.out.println("Student " + i + ": Invalid amount");
                continue;
            }
            
            if (amount >= FEE) {
                System.out.printf("Student %d: P%.2f Fully Paid%n", i, amount);
                fullyPaid++;
            } else if (amount > 0) {
                System.out.printf("Student %d: P%.2f Partial%n", i, amount);
                partial++;
            } else {
                System.out.printf("Student %d: P%.2f Unpaid%n", i, amount);
                unpaid++;
            }
            
            totalCollected += amount;
        }
        
        double remainingBalance = (students * FEE) - totalCollected;
        
        System.out.println("Fully Paid: " + fullyPaid);
        System.out.println("Partial: " + partial);
        System.out.println("Unpaid: " + unpaid);
        System.out.printf("Total Collected: P%.2f%n", totalCollected);
        System.out.printf("Remaining Balance: P%.2f%n", remainingBalance);
        
    }
}