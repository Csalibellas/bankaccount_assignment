package bankaccount;

public class BankAccount {
    private String firstName;
    private String lastName;
    private int accountID;
    protected double balance;

    // Constructor - initializes balance to zero
    public BankAccount() {
        this.balance = 0.0;
    }

    // Deposit - adds to existing balance
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be > 0.");
        }
        balance += amount;
    }

    // Withdrawal - subtracts from existing balance
    public void withdrawal(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal must be > 0.");
        }
        balance -= amount;
    }

    // Getters and setters
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAccountID() {
        return accountID;
    }

    public void setAccountID(int accountID) {
        this.accountID = accountID;
    }

    // getBalance - returns current balance
    public double getBalance() {
        return balance;
    }

    // accountSummary - prints all account information
    public void accountSummary() {
        System.out.println("----- Account Summary -----");
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Account ID: " + accountID);
        System.out.printf("Balance: $%.2f%n", balance);
        System.out.println("---------------------------");
    }
}
