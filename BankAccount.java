package banking;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private final String accountNumber;
    private String holderName;
    private double balance;
    private final List<String> transactionHistory;

    public BankAccount(String accountNumber, String holderName, double initialDeposit) {
        if (!holderName.matches("[a-zA-Z ]+"))
            throw new IllegalArgumentException("Name must contain only alphabetic letters and spaces.");
        this.accountNumber = accountNumber;
        this.holderName = holderName.trim();
        this.balance = initialDeposit;
        this.transactionHistory = new ArrayList<>();
        if (initialDeposit > 0)
            transactionHistory.add("[CREDIT] Account opened | Amount: ₹" + String.format("%.0f", initialDeposit) + " | Balance: ₹" + String.format("%.0f", balance));
    }

    public void deposit(double amount, String note) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit amount must be positive.");
        balance += amount;
        transactionHistory.add("[CREDIT] " + note + " | Amount: ₹" + String.format("%.0f", amount) + " | Balance: ₹" + String.format("%.0f", balance));
    }

    public void withdraw(double amount, String note) {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal amount must be a whole number greater than zero.");
        if (amount != Math.floor(amount)) throw new IllegalArgumentException("Withdrawal amount must be a whole number. No decimals allowed.");
        if (amount > balance) throw new InsufficientFundsException("Insufficient balance. Available: ₹" + String.format("%.0f", balance));
        balance -= amount;
        transactionHistory.add("[DEBIT]  " + note + " | Amount: ₹" + String.format("%.0f", amount) + " | Balance: ₹" + String.format("%.0f", balance));
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName()    { return holderName; }
    public double getBalance()       { return balance; }
    public List<String> getTransactionHistory() { return new ArrayList<>(transactionHistory); }

    @Override
    public String toString() {
        return accountNumber + " | " + holderName + " | ₹" + String.format("%.0f", balance);
    }
}
