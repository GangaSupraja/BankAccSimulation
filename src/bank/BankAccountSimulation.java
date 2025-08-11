package bank;
import java.util.Scanner;
public class BankAccountSimulation {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

        // Create account
        System.out.println("Welcome to Bank Account Simulation!");
        System.out.print("Enter your name to create an account: ");
        String name = scanner.nextLine();
        Account account = new Account(name);
        System.out.println("Account created for " + name );

        // Menu loop
        int choice;
        do {
            System.out.println("====== MENU ======");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Show Balance");
            System.out.println("4. Show Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            
            // Input validation
            while (!scanner.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                scanner.next(); // discard invalid input
            }

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: INR ");
                    double depositAmount = scanner.nextDouble();
                    account.deposit(depositAmount );
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: INR");
                    double withdrawAmount = scanner.nextDouble();
                    account.withdraw(withdrawAmount );
                    break;

                case 3:
                    account.showBalance();
                    break;

                case 4:
                    account.showTransactionHistory();
                    break;

                case 5:
                    System.out.println("Thank you for using our bank simulator. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select between 1 and 5.");
            }

        } while (choice != 5);

        scanner.close();
    }

		

	

}
