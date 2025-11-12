
import java.util.Scanner;


public class BankingApplication {
    public static void main (String[] args) {

        BankAccount obj1 = new BankAccount("XYZ", "BA001");
        obj1.showMenu();

    }
}

class BankAccount {
    int balance;
    int previousTransaction;
    String customerName;
    String customerId;

    public BankAccount(String cname, String cid) {
        customerId = cid;
        customerName = cname;
    }

    

    void deposit (int amount) {
        if(amount != 0){
            balance = balance + amount;
            previousTransaction = amount;
        }

    }

    void withdraw (int amount) {

        if(amount != 0) {
            balance = balance - amount;
            previousTransaction = -amount;
        }
    }

    void getPreviousTransaction () {
        if(previousTransaction > 0) {
            System.out.println("Deposited: "+previousTransaction);
        } 
        else if( previousTransaction < 0) {
            System.out.println("Withdrawn " +Math.abs(previousTransaction)); // the Math.abs() is to return a positive value all the time
        }
        else {
            System.out.println("No Transaction was made.");
        }
    } 

    void showMenu () {
        char option = '\0';
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome "+customerName);
        System.out.println("Your ID is "+customerId);
        System.out.println("\n");
        System.out.println("A. Check Balance");
        System.out.println("B. Deposit");
        System.out.println("C. Withdraw");
        System.out.println("D. View Previous Transaction");
        System.out.println("E. Exit");

        do { 
            System.out.println("====================================================");
            System.out.println("Select an Option");
            System.out.println("====================================================");
            option = scanner.next().charAt(0);
            System.out.println("\n");

            switch (option) {
                case 'A' -> {
                    System.out.println("---------------------------------------------");
                    System.out.println("Current balance is "+balance);
                    System.out.println("\n");
                }

                case 'B' -> {
                    System.out.println("----------------------------------------------");
                    System.out.println("Enter deposit amount");
                    System.out.println("\n");
                    int amount = scanner.nextInt();
                    deposit(amount);
                    System.out.println("\n");
                }
                case 'C' -> { 
                    System.out.println("-----------------------------------------------");
                    System.out.println("Enter amount to withdraw");
                    System.out.println("\n");
                    int amount2 = scanner.nextInt();
                    withdraw(amount2);
                    System.out.println("\n");
                }

                case 'D' -> { 
                    System.out.println("------------------------------------------------");
                    getPreviousTransaction();
                    System.out.println("\n");
                }

                case 'E' -> System.out.println("****************************************************");
                    
                default -> System.out.println("Invalid choice!! Please try again");
            }




        } while (option != 'E');
        System.out.println("Thank you for Banking with US");
        
    }

}