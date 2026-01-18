package bankaccount;

public class BankAccountTest {

    private static void divider(String title) {
        System.out.println("\n==============================");
        System.out.println(title);
        System.out.println("==============================");
    }

    public static void main(String[] args) {

        // BankAccount: basic deposit + withdrawal + summary
        divider("BankAccount: deposit + withdrawal");
        BankAccount base = new BankAccount();
        base.setFirstName("Chic");
        base.setLastName("Salibellas");
        base.setAccountID(1010);

        base.deposit(250.00);
        base.withdrawal(80.00);
        base.accountSummary();

        // CheckingAccount: normal withdrawal (no overdraft)
        divider("CheckingAccount: normal withdrawal (no fee)");
        CheckingAccount chk1 = new CheckingAccount(0.025); // 2.5%
        chk1.setFirstName("Brittani");
        chk1.setLastName("Salibellas");
        chk1.setAccountID(2020);

        chk1.deposit(400.00);
        chk1.processWithdrawal(125.00);
        chk1.displayAccount();

        // CheckingAccount: overdraft triggers $30 fee
        divider("CheckingAccount: overdraft (fee assessed)");
        CheckingAccount chk2 = new CheckingAccount(0.015); // 1.5%
        chk2.setFirstName("Alex");
        chk2.setLastName("Rivera");
        chk2.setAccountID(2021);

        chk2.deposit(60.00);
        chk2.processWithdrawal(100.00); // overdraft + fee
        chk2.displayAccount();

        // Edge case: invalid amounts should throw
        divider("Edge cases: invalid deposit/withdraw");
        try {
            base.deposit(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Expected error (deposit 0): " + e.getMessage());
        }

        try {
            chk1.processWithdrawal(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Expected error (withdraw -5): " + e.getMessage());
        }

        // CheckingAccount: withdrawing exactly the balance (no fee)
        divider("CheckingAccount: withdraw exactly balance");
        CheckingAccount chk3 = new CheckingAccount(0.01); // 1%
        chk3.setFirstName("Jordan");
        chk3.setLastName("Lee");
        chk3.setAccountID(2022);

        chk3.deposit(50.00);
        chk3.processWithdrawal(50.00);
        chk3.displayAccount();
    }
}
