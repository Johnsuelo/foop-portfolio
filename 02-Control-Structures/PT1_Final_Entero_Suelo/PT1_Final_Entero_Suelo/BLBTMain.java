/* SAMPLE RUNS:

Sample Run 1 (Improper Borrow Choice):

input:
Kyle
3
3
3
2
7
2
1
5

output:
=== Borrowed Library Books Tracker ===
Enter student name:
Enter the number of borrowed books to handle (total books CANT be negative NOR surpass 10!):
Fiction:
Reference:
History:
Student name: Kyle
=====================================
Type: 
[1] to Show current borrowed books and fines
[2] to Borrow a book (or multiple)
[3] to Return a book (or multiple)
[4] to See fines and fee payment
[5] to Exit and stop the program
Choose an option: 

========= Borrow a Book =========
Available Books:
[1] Fiction (5 per day)
[2] Reference (15 per day)
[3] History (10 per day)
Choose a book: 

Invalid book! Choose a valid option.
=====================================
Type: 
[1] to Show current borrowed books and fines
[2] to Borrow a book (or multiple)
[3] to Return a book (or multiple)
[4] to See fines and fee payment
[5] to Exit and stop the program
Choose an option: 

========= Borrow a Book =========
Available Books:
[1] Fiction (5 per day)
[2] Reference (15 per day)
[3] History (10 per day)
Choose a book: 

Enter quantity you want to borrow:
Successfully borrowed: 1 book(s)!
=====================================
Type: 
[1] to Show current borrowed books and fines
[2] to Borrow a book (or multiple)
[3] to Return a book (or multiple)
[4] to See fines and fee payment
[5] to Exit and stop the program
Choose an option: 

Thank you for using the Borrowed Library Books Tracker!
========= Final Evaluations =========
Student Name: Kyle
Books in possession: 10
Books borrowed: 1
Books returned: 0
Remaining unpaid fees (this session): P0.00

Sample Run 2 (Bad Return Choice, 1-Week Overdue, & Payment):

input:
Michael
4
5
1
3
12
3
2
5
7
4
600
5

output:
=== Borrowed Library Books Tracker ===
Enter student name:
Enter the number of borrowed books to handle (total books CANT be negative NOR surpass 10!):
Fiction:
Reference:
History:
Student name: Michael
=====================================
Type: 
[1] to Show current borrowed books and fines
[2] to Borrow a book (or multiple)
[3] to Return a book (or multiple)
[4] to See fines and fee payment
[5] to Exit and stop the program
Choose an option: 

=========== Return a Book ===========
Available Books:
[1] Fiction (5 per day)
[2] Reference (15 per day)
[3] History (10 per day)
Choose a Book Type:
Invalid book! Choose a valid option.
=====================================
Type: 
[1] to Show current borrowed books and fines
[2] to Borrow a book (or multiple)
[3] to Return a book (or multiple)
[4] to See fines and fee payment
[5] to Exit and stop the program
Choose an option: 

=========== Return a Book ===========
Available Books:
[1] Fiction (5 per day)
[2] Reference (15 per day)
[3] History (10 per day)
Choose a Book Type:
Enter quantity to return:
Enter days overdue:
Successfully returned 5 book(s)!
Overdue fines: P525.00
Total unpaid fines: P525.00
=====================================
Type: 
[1] to Show current borrowed books and fines
[2] to Borrow a book (or multiple)
[3] to Return a book (or multiple)
[4] to See fines and fee payment
[5] to Exit and stop the program
Choose an option: 

======== Overdues and Payment ========
Current unpaid fines: P525.00
Enter payment amount: P
Payment successful!
Amount Paid: P600.00
Change: P75.00
Remaining unpaid fines: P0.00
=====================================
Type: 
[1] to Show current borrowed books and fines
[2] to Borrow a book (or multiple)
[3] to Return a book (or multiple)
[4] to See fines and fee payment
[5] to Exit and stop the program
Choose an option: 

Thank you for using the Borrowed Library Books Tracker!
========= Final Evaluations =========
Student Name: Michael
Books in possession: 5
Books borrowed: 0
Books returned: 5
Remaining unpaid fees (this session): P0.00

Sample Case 3 (Borrowing Limit & Partial Payment):

input:
Jake
4
3
2
1
2
1
4
3
2
3
2
4
100
1
5

output:
=== Borrowed Library Books Tracker ===
Enter student name: Jake
Enter the number of borrowed books to handle (total books CANT be negative NOR surpass 10!):
Fiction: 4
Reference: 3
History: 2
Student name: Jake
=====================================
Type: 
[1] to Show current borrowed books and fines
[2] to Borrow a book (or multiple)
[3] to Return a book (or multiple)
[4] to See fines and fee payment
[5] to Exit and stop the program
Choose an option: 
1
====================================
Student name: Jake
Book Type            Number
Fiction                 4
Reference               3
History                 2

Total Books: 9
Overdue return fees: P0.00
=====================================
Type: 
[1] to Show current borrowed books and fines
[2] to Borrow a book (or multiple)
[3] to Return a book (or multiple)
[4] to See fines and fee payment
[5] to Exit and stop the program
Choose an option: 
2
========= Borrow a Book =========
Available Books:
[1] Fiction (5 per day)
[2] Reference (15 per day)
[3] History (10 per day)
Choose a book: 
1
Enter quantity you want to borrow: 4
Borrowing limit exceeded!
You can only borrow up to 10 books.
=====================================
Type: 
[1] to Show current borrowed books and fines
[2] to Borrow a book (or multiple)
[3] to Return a book (or multiple)
[4] to See fines and fee payment
[5] to Exit and stop the program
Choose an option: 
3
=========== Return a Book ===========
Available Books:
[1] Fiction (5 per day)
[2] Reference (15 per day)
[3] History (10 per day)
Choose a Book Type: 2
Enter quantity to return: 3
Enter days overdue: 2
Successfully returned 3 book(s)!
Overdue fines: P90.00
Total unpaid fines: P90.00
=====================================
Type: 
[1] to Show current borrowed books and fines
[2] to Borrow a book (or multiple)
[3] to Return a book (or multiple)
[4] to See fines and fee payment
[5] to Exit and stop the program
Choose an option: 
4
======== Overdues and Payment ========
Current unpaid fines: P90.00
Enter payment amount: P100
Payment successful!
Amount Paid: P100.00
Change: P10.00
Remaining unpaid fines: P0.00
=====================================
Type: 
[1] to Show current borrowed books and fines
[2] to Borrow a book (or multiple)
[3] to Return a book (or multiple)
[4] to See fines and fee payment
[5] to Exit and stop the program
Choose an option: 
1
====================================
Student name: Jake
Book Type            Number
Fiction                 4
Reference               0
History                 2

Total Books: 6
Overdue return fees: P0.00
=====================================
Type: 
[1] to Show current borrowed books and fines
[2] to Borrow a book (or multiple)
[3] to Return a book (or multiple)
[4] to See fines and fee payment
[5] to Exit and stop the program
Choose an option: 
5
Thank you for using the Borrowed Library Books Tracker!
========= Final Evaluations =========
Student Name: Jake
Books in possession: 6
Books borrowed: 0
Books returned: 3
Remaining unpaid fees (this session): P0.00
*/

import java.util.Scanner;

public class BLBTMain{
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== Borrowed Library Books Tracker ===");
        System.out.print("Enter student name: ");
        String name = input.nextLine();

        int totalBooks = 0;
        int bookFiction = 0;
        int bookReference = 0;
        int bookHistory = 0;

      do {
            System.out.println("Enter the number of borrowed books to handle (total books CANT be negative NOR surpass 10!):");
            System.out.print("Fiction: ");
            bookFiction = input.nextInt();
            System.out.print("Reference: ");
            bookReference = input.nextInt();
            System.out.print("History: ");
            bookHistory = input.nextInt();
            totalBooks = bookFiction+bookReference+bookHistory;
            
            if (bookFiction < 0 || bookReference < 0 || bookHistory < 0){
                System.out.println("Negative values are not accepted!");
            } else if (totalBooks > 10){
                System.out.println("The total amount of books has exceeded the limit (10)!");
            } else {
                break;
            }
        } while (totalBooks < 0 || totalBooks >= 10 || bookFiction < 0 || bookReference < 10 || bookHistory < 0);


        System.out.printf("Student name: %s%n", name);

        int switchCase;

        int daysOverdue = 0; // used in case 3: returning books

        final double bookFeeFic = 5.00;
        final double bookFeeRef = 15.00;
        final double bookFeeHis = 10.00;
        

        double totalFee = 0; // this tracks accumulated unpaid overdue fines

        int sessionBorrowedBooks = 0; // counts number of books BORROWED in this session (case 2)
        int sessionReturnedBooks = 0; // counts number of books RETURNED in this session (case 3)
        //variable for case 2 and case 3
        int chosenBook;
        int quantity;
        int availableBooks;
        double fine;
        double paymentAmount;
        double change;

        do {
            System.out.println("=====================================");
            System.out.println("Type: ");
            System.out.printf("[1] to Show current borrowed books and fines%n[2] to Borrow a book (or multiple)%n[3] to Return a book (or multiple)%n[4] to See fines and fee payment%n[5] to Exit and stop the program%n");
            System.out.println("Choose an option: ");
            switchCase = input.nextInt();
            
            switch (switchCase){
            case 1: // show current borrowed books
                System.out.println("====================================");
                System.out.printf("Student name: %s%n", name);
                System.out.printf("%-20s %6s%n", "Book Type", "Number");
                System.out.printf("%-20s %4d%n", "Fiction", bookFiction);
                System.out.printf("%-20s %4d%n", "Reference", bookReference);
                System.out.printf("%-20s %4d%n%n", "History", bookHistory);
                System.out.printf("Total Books: %d%n", totalBooks);
                System.out.printf("Overdue return fees: P%.2f%n", totalFee); // only shows up when user returns a book (added to fine)
                break;
            case 2: // borrow a book/s
                if (totalBooks > 10){
                    System.out.printf("You already have too many books (%d > 10)! Return a book (or multiple) to use this option.%n", totalBooks);
                    break;
                }
                System.out.println("========= Borrow a Book =========");
                System.out.println("Available Books:");
                System.out.printf("[1] Fiction (5 per day)%n[2] Reference (15 per day)%n[3] History (10 per day)%n");

                System.out.println("Choose a book: ");
                chosenBook = input.nextInt();
                
                if (chosenBook != 1 && chosenBook != 2 && chosenBook != 3){
                    System.out.println("Invalid book! Choose a valid option.");
                    break;
                }

                System.out.print("Enter quantity you want to borrow: ");
                quantity = input.nextInt();

                if (quantity <= 0) {
                    System.out.println("Invalid quantity! Type a valid amount.");
                    continue;
                }

                if (totalBooks + quantity > 10) {
                    System.out.println("Borrowing limit exceeded!");
                    System.out.println("You can only borrow up to 10 books.");
                    continue;
                }

                switch (chosenBook) {
                    case 1:
                        bookFiction += quantity;
                        break;
                    case 2:
                        bookReference += quantity;
                        break;
                    case 3:
                        bookHistory += quantity;
                        break;
                    default:
                        System.out.println("Invalid book!");
                        break;  
                }

                if (chosenBook >= 1 && chosenBook <= 3) {
                    totalBooks += quantity;
                    sessionBorrowedBooks += quantity;

                    System.out.println("Successfully borrowed: " + quantity + " book(s)!");
                }
                break;
            case 3: // return a book/s
                System.out.println("=========== Return a Book ===========");
                System.out.println("Available Books:");
                System.out.printf("[1] Fiction (5 per day)%n[2] Reference (15 per day)%n[3] History (10 per day)%n");

                System.out.print("Choose a Book Type: ");
                chosenBook = input.nextInt();
                
                availableBooks = 0;

                switch (chosenBook) {
                    case 1:
                        availableBooks = bookFiction;
                        break;
                    case 2:
                        availableBooks = bookReference;
                        break;
                    case 3:
                        availableBooks = bookHistory;
                        break;
                    default:
                        System.out.println("Invalid book! Choose a valid option.");
                        continue; 
                }

                System.out.print("Enter quantity to return: ");
                quantity = input.nextInt();

                if (quantity <= 0) {
                    System.out.println("Invalid quantity! Type a valid amount.");
                    continue;
                }

                if (quantity > availableBooks) {
                    System.out.println("The amount of books that you are returning is above your current amount! Type a valid amount.");
                    break;
                }

                System.out.print("Enter days overdue: ");
                daysOverdue = input.nextInt();

                if (daysOverdue < 0) {
                    System.out.println("Invalid number of overdue days! Type a valid amount.");
                    break;
                }

                fine = 0.00;

                switch (chosenBook) {
                    case 1:
                        fine = quantity * daysOverdue * bookFeeFic;
                        bookFiction -= quantity;
                        break;
                    case 2:
                        fine = quantity * daysOverdue * bookFeeRef;
                        bookReference -= quantity;
                        break;
                    case 3:
                        fine = quantity * daysOverdue * bookFeeHis;
                        bookHistory -= quantity;
                        break;
                }

                totalBooks -= quantity;
                sessionReturnedBooks += quantity;
                totalFee += fine;

                System.out.println("Successfully returned " + quantity + " book(s)!");
                System.out.printf("Overdue fines: P%.2f%n", fine);
                System.out.printf("Total unpaid fines: P%.2f%n", totalFee);

                break;
            case 4: // overdues, fines, and fee payment
                System.out.println("======== Overdues and Payment ========");
                System.out.printf("Current unpaid fines: P%.2f%n", totalFee);

                if (totalFee == 0) {
                    System.out.println("You do not have any overdues!");
                    break;
                }

                System.out.print("Enter payment amount: P");
                paymentAmount = input.nextDouble();

                if (paymentAmount <= 0) {
                    System.out.println("Invalid payment amount!");
                    break;
                } else if (paymentAmount >= totalFee) {
                    change = paymentAmount-totalFee;
                    totalFee = 0;
                    
                    System.out.println("Payment successful!");
                    System.out.printf("Amount Paid: P%.2f%n", paymentAmount);
                    System.out.printf("Change: P%.2f%n", change);
                    System.out.printf("Remaining unpaid fines: P%.2f%n", totalFee);
                } else {
                    change = 0;
                    totalFee -= paymentAmount;

                    System.out.println("Payment successful!");
                    System.out.printf("Amount Paid: P%.2f%n", paymentAmount);
                    System.out.printf("Change: P%.2f%n", change);
                    System.out.printf("Remaining unpaid fines: P%.2f%n", totalFee);
                }

                break;
                // paying goes here (note: only works for returned books in THIS session (if statement for if sessionReturnedBooks >= 1))
            case 5:
                System.out.println("Thank you for using the Borrowed Library Books Tracker!");
                break;
            default:
                System.out.println("Invalid choice! Please enter a valid menu option from the list above.");
                continue;
            }

        } while (switchCase != 5);
        System.out.println("========= Final Evaluations =========");
        System.out.printf("Student Name: %s%n", name);
        System.out.printf("Books in possession: %d%n", totalBooks);
        System.out.printf("Books borrowed: %d%n", sessionBorrowedBooks);
        System.out.printf("Books returned: %d%n", sessionReturnedBooks);
        System.out.printf("Remaining unpaid fees (this session): P%.2f%n", totalFee);
    }
}