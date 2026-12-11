import java.util.Scanner;

public class SueloWallet {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double balance, amount;
        int choice;
        
        balance = input.nextDouble();
        
        do {
            choice = input.nextInt();
            
            switch (choice){
                case 1:
                    amount = input.nextDouble();
                    balance = balance + amount;
                    
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", amount, balance);
                    break;
                case 2:
                    amount = input.nextDouble();
                    if (balance >= amount) {
                        balance = balance - amount;
                        
                        System.out.printf("Payment: P%.2f | Balance: P%.2f%n", amount, balance);
                    } else {
                        System.out.println("Payment declined. Not enough balance.");
                    }
                    break;
                case 3:
                    System.out.printf("Balance: P%.2f%n", balance);
                    break;
                case 4:
                    System.out.println("Thank you!");
                    break;
                default:
                System.out.println("Invalid choice.");
            }
        } while (choice != 4);
        
        System.out.printf("Final Balance: P%.2f%n", balance);
    }
}