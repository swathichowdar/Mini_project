package banking;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class BankingSystem {
    private final Map<String, BankAccount> accounts = new HashMap<>();
    private int counter = 1;

    private String generateAccountNumber() {
        return "ACC" + String.format("%03d", counter++);
    }

    public BankAccount createAccount(String name, double initialDeposit) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Name cannot be empty.");
        if (!name.trim().matches("[a-zA-Z ]+"))
            throw new IllegalArgumentException("Name must contain only alphabetic letters and spaces.");
        if (initialDeposit < 0)
            throw new IllegalArgumentException("Initial deposit cannot be negative.");
        String accNum = generateAccountNumber();
        BankAccount account = new BankAccount(accNum, name.trim(), initialDeposit);
        accounts.put(accNum, account);
        return account;
    }

    public BankAccount getAccount(String accountNumber) {
        if (accountNumber == null) throw new IllegalArgumentException("Account number cannot be null.");
        BankAccount acc = accounts.get(accountNumber.trim().toUpperCase());
        if (acc == null) throw new IllegalArgumentException("Account not found: " + accountNumber.trim().toUpperCase());
        return acc;
    }

    public void deposit(String accountNumber, double amount, String note) {
        getAccount(accountNumber).deposit(amount, note.isEmpty() ? "Deposit" : note);
    }

    public void withdraw(String accountNumber, double amount, String note) {
        if (amount != Math.floor(amount))
            throw new IllegalArgumentException("Withdrawal amount must be a whole number only. No decimal points allowed (e.g. use 500 not 500.50).");
        getAccount(accountNumber).withdraw(amount, note.isEmpty() ? "Withdrawal" : note);
    }

    public void transfer(String fromAccNum, String toAccNum, double amount) {
        if (fromAccNum.trim().equalsIgnoreCase(toAccNum.trim()))
            throw new IllegalArgumentException("Cannot transfer to the same account.");
        BankAccount from = getAccount(fromAccNum);
        BankAccount to   = getAccount(toAccNum);
        if (amount <= 0) throw new IllegalArgumentException("Transfer amount must be positive.");
        if (amount != Math.floor(amount))
            throw new IllegalArgumentException("Transfer amount must be a whole number. No decimals allowed.");
        if (amount > from.getBalance())
            throw new InsufficientFundsException("Insufficient balance in " + from.getAccountNumber() + ". Available: ₹" + String.format("%.0f", from.getBalance()));
        from.withdraw(amount, "Transfer to " + to.getAccountNumber() + " (" + to.getHolderName() + ")");
        to.deposit(amount,   "Transfer from " + from.getAccountNumber() + " (" + from.getHolderName() + ")");
    }

    public double getBalance(String accountNumber) {
        return getAccount(accountNumber).getBalance();
    }

    public Collection<BankAccount> getAllAccounts() { return accounts.values(); }
    public int getTotalAccounts()                   { return accounts.size(); }
}
