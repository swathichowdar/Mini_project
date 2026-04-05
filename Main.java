package banking;

import java.util.List;
import java.util.Scanner;

public class Main {
    static final String RESET  = "\u001B[0m";
    static final String BOLD   = "\u001B[1m";
    static final String GREEN  = "\u001B[32m";
    static final String RED    = "\u001B[31m";
    static final String CYAN   = "\u001B[36m";
    static final String YELLOW = "\u001B[33m";
    static final String BLUE   = "\u001B[34m";
    static final String MAGENTA= "\u001B[35m";

    public static void main(String[] args) {
        BankingSystem bank = new BankingSystem();
        Scanner scanner = new Scanner(System.in);
        printBanner();
        while (true) {
            printMenu();
            System.out.print(BOLD + "  Enter choice: " + RESET);
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> createAccount(bank, scanner);
                case "2" -> depositMoney(bank, scanner);
                case "3" -> withdrawMoney(bank, scanner);
                case "4" -> transferMoney(bank, scanner);
                case "5" -> checkBalance(bank, scanner);
                case "6" -> viewHistory(bank, scanner);
                case "7" -> listAccounts(bank);
                case "0" -> { System.out.println(CYAN + "\n  Goodbye! Thank you for banking with NovBank.\n" + RESET); scanner.close(); return; }
                default  -> printError("Invalid option. Choose 0-7.");
            }
        }
    }

    static void printBanner() {
        System.out.println(MAGENTA + BOLD);
        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.println("  ║        NovBank — Banking System      ║");
        System.out.println("  ║  Whole numbers only for withdrawals  ║");
        System.out.println("  ╚══════════════════════════════════════╝" + RESET);
    }

    static void printMenu() {
        System.out.println(CYAN + "\n  ┌─────────────────────────────────┐");
        System.out.println("  │           MAIN MENU             │");
        System.out.println("  ├─────────────────────────────────┤");
        System.out.println("  │  1. Create Account              │");
        System.out.println("  │  2. Deposit Money               │");
        System.out.println("  │  3. Withdraw Money (int only)   │");
        System.out.println("  │  4. Transfer Money              │");
        System.out.println("  │  5. Check Balance               │");
        System.out.println("  │  6. Transaction History         │");
        System.out.println("  │  7. List All Accounts           │");
        System.out.println("  │  0. Exit                        │");
        System.out.println("  └─────────────────────────────────┘" + RESET);
    }

    static void createAccount(BankingSystem bank, Scanner sc) {
        System.out.println(CYAN + "\n  ── Create New Account ──" + RESET);
        System.out.print("  Holder name (letters only): ");
        String name = sc.nextLine().trim();
        System.out.print("  Opening deposit (₹): ");
        try {
            double deposit = Double.parseDouble(sc.nextLine().trim());
            BankAccount acc = bank.createAccount(name, deposit);
            printSuccess("Account created! Number: " + acc.getAccountNumber() + " | " + acc.getHolderName() + " | ₹" + String.format("%.0f", acc.getBalance()));
        } catch (NumberFormatException e) { printError("Invalid amount."); }
          catch (IllegalArgumentException e) { printError(e.getMessage()); }
    }

    static void depositMoney(BankingSystem bank, Scanner sc) {
        System.out.println(CYAN + "\n  ── Deposit ──" + RESET);
        System.out.print("  Account number: ");
        String acc = sc.nextLine().trim();
        System.out.print("  Amount (₹): ");
        try {
            double amt = Double.parseDouble(sc.nextLine().trim());
            System.out.print("  Note (optional): ");
            String note = sc.nextLine().trim();
            bank.deposit(acc, amt, note);
            printSuccess("Deposited ₹" + String.format("%.0f", amt) + ". New balance: ₹" + String.format("%.0f", bank.getBalance(acc)));
        } catch (NumberFormatException e) { printError("Invalid amount."); }
          catch (Exception e) { printError(e.getMessage()); }
    }

    static void withdrawMoney(BankingSystem bank, Scanner sc) {
        System.out.println(CYAN + "\n  ── Withdraw (whole numbers only) ──" + RESET);
        System.out.print("  Account number: ");
        String acc = sc.nextLine().trim();
        System.out.print("  Amount (₹, whole number only e.g. 500): ");
        try {
            String raw = sc.nextLine().trim();
            if (raw.contains(".")) { printError("ERROR: Decimal points not allowed in withdrawal. Enter a whole number like 500 or 1000."); return; }
            double amt = Double.parseDouble(raw);
            System.out.print("  Note (optional): ");
            String note = sc.nextLine().trim();
            bank.withdraw(acc, amt, note);
            printSuccess("Withdrawn ₹" + String.format("%.0f", amt) + ". Remaining: ₹" + String.format("%.0f", bank.getBalance(acc)));
        } catch (NumberFormatException e) { printError("Invalid amount. Enter a whole number."); }
          catch (InsufficientFundsException e) { printError("INSUFFICIENT FUNDS: " + e.getMessage()); }
          catch (Exception e) { printError(e.getMessage()); }
    }

    static void transferMoney(BankingSystem bank, Scanner sc) {
        System.out.println(CYAN + "\n  ── Transfer Money ──" + RESET);
        System.out.print("  From account: ");
        String from = sc.nextLine().trim();
        System.out.print("  To account:   ");
        String to = sc.nextLine().trim();
        System.out.print("  Amount (₹, whole number): ");
        try {
            String raw = sc.nextLine().trim();
            if (raw.contains(".")) { printError("ERROR: Decimal points not allowed. Enter a whole number."); return; }
            double amt = Double.parseDouble(raw);
            bank.transfer(from, to, amt);
            printSuccess("Transferred ₹" + String.format("%.0f", amt) + " from " + from.toUpperCase() + " → " + to.toUpperCase());
        } catch (NumberFormatException e) { printError("Invalid amount."); }
          catch (InsufficientFundsException e) { printError("INSUFFICIENT FUNDS: " + e.getMessage()); }
          catch (Exception e) { printError(e.getMessage()); }
    }

    static void checkBalance(BankingSystem bank, Scanner sc) {
        System.out.println(CYAN + "\n  ── Check Balance ──" + RESET);
        System.out.print("  Account number: ");
        try {
            BankAccount a = bank.getAccount(sc.nextLine().trim());
            System.out.println(GREEN + "\n  ┌────────────────────────────────────┐");
            System.out.printf ("  │  %-35s│%n", a.getHolderName());
            System.out.printf ("  │  Account: %-26s│%n", a.getAccountNumber());
            System.out.printf ("  │  Balance: ₹%-25s│%n", String.format("%.0f", a.getBalance()));
            System.out.println("  └────────────────────────────────────┘" + RESET);
        } catch (Exception e) { printError(e.getMessage()); }
    }

    static void viewHistory(BankingSystem bank, Scanner sc) {
        System.out.println(CYAN + "\n  ── Transaction History ──" + RESET);
        System.out.print("  Account number: ");
        try {
            BankAccount a = bank.getAccount(sc.nextLine().trim());
            List<String> h = a.getTransactionHistory();
            if (h.isEmpty()) { System.out.println(YELLOW + "  No transactions yet." + RESET); return; }
            System.out.println(BLUE + "\n  " + a.getAccountNumber() + " | " + a.getHolderName() + RESET);
            System.out.println("  " + "─".repeat(65));
            for (int i = h.size()-1; i >= 0; i--)
                System.out.println((h.get(i).startsWith("[CREDIT]") ? GREEN : RED) + "  " + (h.size()-i) + ". " + h.get(i) + RESET);
            System.out.println("  " + "─".repeat(65));
        } catch (Exception e) { printError(e.getMessage()); }
    }

    static void listAccounts(BankingSystem bank) {
        System.out.println(CYAN + "\n  ── All Accounts (" + bank.getTotalAccounts() + ") ──" + RESET);
        if (bank.getTotalAccounts() == 0) { System.out.println(YELLOW + "  No accounts." + RESET); return; }
        System.out.println(BLUE + "  " + "─".repeat(54) + RESET);
        System.out.printf(BOLD + "  %-10s %-22s %s%n" + RESET, "ACC NO.", "NAME", "BALANCE");
        System.out.println(BLUE + "  " + "─".repeat(54) + RESET);
        for (BankAccount a : bank.getAllAccounts())
            System.out.printf("  %-10s %-22s ₹%s%n", a.getAccountNumber(), a.getHolderName(), String.format("%.0f", a.getBalance()));
        System.out.println(BLUE + "  " + "─".repeat(54) + RESET);
    }

    static void printSuccess(String m) { System.out.println(GREEN   + "\n  ✓ " + m + RESET); }
    static void printError(String m)   { System.out.println(RED+BOLD + "\n  ✗ ERROR: " + m + RESET); }
}
