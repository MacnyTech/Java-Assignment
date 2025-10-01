// QUESTION 1: Banking System Implementation

import java.io.*;
import java.util.Date;
import java.text.SimpleDateFormat;


abstract class Bank {
    // Protected access modifier allows subclasses to access these fields directly
    protected String accountName;
    protected double balance;

    // Constructor to initialize account name and starting balance
    public Bank(String accountName, double initialBalance) {
        this.accountName = accountName;
        this.balance = initialBalance >= 0 ? initialBalance : 0; // Ensure non-negative balance
    }


    // Utility method to record transactions in file
    protected void recordTransaction(String transactionType, double amount, boolean success) {
        try {
            // FileWriter with append mode adds to existing file
            FileWriter writer = new FileWriter("Bank.txt", true);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

            String status = success ? "SUCCESS" : "FAILED";
            String record = String.format("[%s] Account: %s | %s: $%.2f | Balance: $%.2f | Status: %s%n",
                    sdf.format(new Date()), accountName, transactionType,
                    amount, balance, status);

            writer.write(record);
            writer.close();
        } catch (IOException e) {
            System.err.println("Error writing to Bank.txt: " + e.getMessage());
        }
    }
}


class Account extends Bank {

    // Constructor calls parent constructor
    public Account(String accountName, double initialBalance) {
        super(accountName, initialBalance);
        // Record account creation
        recordTransaction("ACCOUNT_CREATED", initialBalance, true);
        System.out.println("Account created for: " + accountName + " with balance: $" + initialBalance);
    }


    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            recordTransaction("DEPOSIT", amount, true);
            System.out.println("Deposited $" + amount + ". New balance: $" + balance);
        } else {
            recordTransaction("DEPOSIT", amount, false);
            System.out.println("Invalid deposit amount. Amount must be greater than 0.");
        }
    }


    public void withdraw(double amount) {
        if (amount <= 0) {
            recordTransaction("WITHDRAWAL", amount, false);
            System.out.println("Invalid withdrawal amount. Amount must be greater than 0.");
            return;
        }

        if (amount > balance) {
            recordTransaction("WITHDRAWAL", amount, false);
            System.out.println("Withdrawal amount exceeded account balance");
            return;
        }

        balance -= amount;
        recordTransaction("WITHDRAWAL", amount, true);
        System.out.println("Withdrew $" + amount + ". New balance: $" + balance);
    }


    public double getBalance() {
        return balance;
    }

    // Additional utility method to display account info
    public void displayAccountInfo() {
        System.out.println(" = Account Information = ");
        System.out.println("Account Name: " + accountName);
        System.out.println("Current Balance: $" + String.format("%.2f", balance));
        System.out.println("===========================");
    }
}


class AccountTest {
    static void main() {
        System.out.println("=== Banking System Test ===\n");

        // Test 1: Create account with initial balance
        System.out.println("Test 1: Creating account...");
        Account account1 = new Account("Matipa Machangu", 1000.00);
        account1.displayAccountInfo();
        System.out.println();

        // Test 2: Valid deposit
        System.out.println("Test 2: Valid deposit...");
        account1.deposit(250.50);
        System.out.println("Balance after deposit: $" + account1.getBalance());
        System.out.println();

        // Test 3: Invalid deposit (negative amount)
        System.out.println("Test 3: Invalid deposit (negative amount)...");
        account1.deposit(-50.00);
        System.out.println("Balance remains: $" + account1.getBalance());
        System.out.println();

        // Test 4: Valid withdrawal
        System.out.println("Test 4: Valid withdrawal...");
        account1.withdraw(200.00);
        System.out.println("Balance after withdrawal: $" + account1.getBalance());
        System.out.println();

        // Test 5: Withdrawal exceeding balance
        System.out.println("Test 5: Withdrawal exceeding balance...");
        account1.withdraw(2000.00);
        System.out.println("Balance remains: $" + account1.getBalance());
        System.out.println();

        // Test 6: Invalid withdrawal (negative amount)
        System.out.println("Test 6: Invalid withdrawal (negative amount)...");
        account1.withdraw(-100.00);
        System.out.println("Balance remains: $" + account1.getBalance());
        System.out.println();

        // Test 7: Multiple operations
        System.out.println("Test 7: Multiple operations...");
        account1.deposit(500.00);
        account1.withdraw(300.00);
        account1.displayAccountInfo();

        // Test 8: Create another account to test independence
        System.out.println("\nTest 8: Creating second account...");
        Account account2 = new Account("Nyasha Nyekete", 500.00);
        account2.deposit(100.00);
        account2.withdraw(50.00);

        System.out.println("\nFinal account states:");
        account1.displayAccountInfo();
        account2.displayAccountInfo();

        System.out.println("\n=== All transactions have been recorded in Bank.txt ===");
    }
}
