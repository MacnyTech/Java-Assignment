import java.util.*;

// CUSTOM EXCEPTION

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

// BANK ACCOUNT CLASS

class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient Balance! Available: $" + balance +
                    ", Requested: $" + amount);
        }
        balance -= amount;
        System.out.println("Withdrawal successful. New Balance: $" + balance);
    }
}

// MAIN CLASS =
public class Question2 {
    static void main() {

        // Part A: Stream Filtering

        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(1, 4, 5, 20, 30, 6));
        System.out.println("Original List: " + numbers);

        List<Integer> divisibleBy5 = numbers.stream()
                .filter(n -> n % 5 == 0)
                .toList();

        System.out.println("Numbers divisible by 5: " + divisibleBy5);

        // Part B: Custom Exception

        BankAccount account = new BankAccount(1000.0);

        try {
            account.withdraw(500.0); // success
            account.withdraw(800.0); // triggers exception
        } catch (InsufficientBalanceException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        }
    }
}
