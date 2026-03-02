import java.util.*;
public class transaction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your pin:");
        int current_balance = 0;
        int pin = sc.nextInt();
        System.out.println("Welcome to the ATM!");
        while (true) {
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");
        System.out.println("4. Exit");
        
        System.out.println("Enter your choise(1-4): ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
            System.out.print("Enter the amount you want to deposit:");
            int deposit = sc.nextInt();
            System.out.println("You have deposited " + deposit + " successfully!");
            current_balance = 0 + deposit;
            System.out.println("Your current balance is " + current_balance);
            break;
            case 2:
            System.out.print("Enter amount you want to withdraw:");
            int withdraw = sc.nextInt();
            if (withdraw >= current_balance) {
                System.out.println("Insufficient balance!");
                } else {
                    System.out.println("You have withdrawn " + withdraw + " successfully!");
                    int new_balance = current_balance - withdraw;
                    System.out.println("Your current balance is " + new_balance);

                }
                break;
                case 3:
                
                System.out.println("Your Total balance is: " + current_balance);
                
                
                break;
                case 4:
                System.out.println("Thank you for using our ATM! ");
                System.out.println("Visit us again!");
                System.exit(0); 
                default:
                System.out.println("Invalid choice! Please choose a valid option.");

            }
        }
        
    }
    }
