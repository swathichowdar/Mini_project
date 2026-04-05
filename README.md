# NovBank v3 — Colorful Banking System

Dark neon UI with vibrant gradients, error modals, and strict integer-only withdrawals.

## What's new in v3
- **Colorful dark neon UI** — pink/purple/cyan gradient theme
- **No decimal points in withdraw/transfer** — real-time validation + error modal popup
- **Error modal popup** — detailed error with title, message, and tip
- **Animated live badge** in header
- **Top stats bar** — total accounts, total balance, total transactions
- **Real-time input highlighting** — name turns red for special chars, amount turns red for decimals

---

## Structure

```
banking3/
├── web/
│   └── index.html          ← Open in browser (no server needed)
├── data/
│   └── accounts.json       ← Sample data
├── src/
│   └── banking/
│       ├── Main.java
│       ├── BankingSystem.java
│       ├── BankAccount.java
│       └── InsufficientFundsException.java
└── README.md
```

---

## Java — Compile & Run

```bash
cd banking3
javac -d out src/banking/*.java
java -cp out banking.Main
```

---

## Validation Rules

| Field      | Rule                                          |
|------------|-----------------------------------------------|
| Name       | Letters + spaces only `[a-zA-Z ]`             |
| Withdraw   | Whole integers only — no `.` decimal points   |
| Transfer   | Whole integers only — no `.` decimal points   |
| Deposit    | Any positive number                           |
| Balance    | Cannot go below ₹0                            |
