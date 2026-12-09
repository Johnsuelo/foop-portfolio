import java.util.Scanner;

public class SueloLibrary{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        char book = input.next().charAt(0);
        int daysOverdue = input.nextInt();
        
        double ratePerDay;
        
        if (book == 'R') {
            ratePerDay = 20.00;
        }
        else if (book == 'F') {
            ratePerDay = 10.00;
        }
        else {
            ratePerDay = 5.00;
        }
        
        double fine = daysOverdue * ratePerDay;
        
        System.out.printf("Borrower: %s%n", name);
        System.out.printf("Days Overdue: %d%n", daysOverdue);
        System.out.printf("Fine: P%.2f%n", fine);
        
        if (fine >= 100.00) {
            System.out.println("Borrowing: Suspended");
        }
        else {
            System.out.println("Borrowing: Allowed");
        }
        
        
    }
}