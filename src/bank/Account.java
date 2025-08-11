package bank;
import java.util.ArrayList;
public class Account {
	private String ownerName;
    private double balance;
    private ArrayList<Transaction> transactionHistory;

    public Account(String ownerName) {
        this.ownerName = ownerName;
        this.balance = 0.0;
        this.transactionHistory = new ArrayList<>();
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        transactionHistory.add(new Transaction("Deposit", amount));
        System.out.println("Deposited INR" + amount + ". Current balance: INR" + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds.");
            return;
        }
        balance -= amount;
        transactionHistory.add(new Transaction("Withdraw", amount));
        System.out.println("Withdrew INR" + amount + ". Current balance: INR" + balance);
    }

    public void showBalance() {
        System.out.println("Current balance: INR" + balance);
    }

    public void showTransactionHistory() {
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        System.out.println("Transaction History:");
        for (Transaction t : transactionHistory) {
            System.out.println(t);
        }
    }

}
