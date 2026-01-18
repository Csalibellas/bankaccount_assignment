package bankaccount;

public class CheckingAccount extends BankAccount {
    private double interestRate; // example: 0.02 = 2%

    public CheckingAccount() {
        super();
        this.interestRate = 0.0;
    }

    public CheckingAccount(double interestRate) {
        super();
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    // Allows overdraft and applies a $30 fee when overdrafting
    public void processWithdrawal(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal must be > 0.");
        }

        if (amount > balance) {
            balance = balance - amount - 30.0;
            System.out.println("Overdraft withdrawal processed. A $30 fee has been assessed.");
            System.out.printf("New balance (may be negative): $%.2f%n", balance);
        } else {
            withdrawal(amount);
            System.out.printf("Withdrawal processed. New balance: $%.2f%n", balance);
        }
    }

    // Displays all superclass attributes plus interest rate
    public void displayAccount() {
        System.out.println("----- Checking Account -----");
        System.out.println("Name: " + getFirstName() + " " + getLastName());
        System.out.println("Account ID: " + getAccountID());
        System.out.printf("Balance: $%.2f%n", getBalance());
        System.out.printf("Interest Rate: %.2f%%%n", interestRate * 100.0);
        System.out.println("----------------------------");
    }
}

