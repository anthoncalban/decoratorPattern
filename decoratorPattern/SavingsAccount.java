public class SavingsAccount implements BankAccount {
    private String accountNumber;
    private String accountName;
    private double balance;

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String showAccountType() {
        return "Savings Account";
    }

    public double getInterestRate() {
        return 0.01;
    }

    public double getBalance() {
        return balance;
    }

    public String showBenefits() {
        return "Standard Savings Account";
    }

    public double computeBalanceWithInterest() {
        return balance + (balance * getInterestRate());
    }

    public String showInfo() {
        return "Account number: " + accountNumber + "\n" +
               "Account name: " + accountName + "\n" +
               "Balance: " + balance;
    }
}
