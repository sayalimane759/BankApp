public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Deposit money
    public void deposit(double amount) {
        if(amount > 0) {
            balance += amount;
        } else {
            throw new IllegalArgumentException("Deposit amount must be positive!");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {
        if(amount > balance) {
            throw new IllegalArgumentException("Insufficient balance!");
        }
        if(amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive!");
        }
        balance -= amount;
    }

    // Check balance
    public double getBalance() {
        return balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}
