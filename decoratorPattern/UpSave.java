public class UpSave implements BankAccount, BankAccountDecorator {
    private BankAccount account;

    public UpSave(BankAccount account) {
        this.account = account;
    }

    public void setBankAccount(BankAccount account) {
        this.account = account;
    }

    public String showAccountType() {
        return "UpSave";
    }

    public double getInterestRate() {
        return 0.04;
    }

    public double getBalance() {
        return account.getBalance();
    }

    public String showBenefits() {
        return account.showBenefits() + ", With Insurance";
    }

    public double computeBalanceWithInterest() {
        return getBalance() + (getBalance() * getInterestRate());
    }

    public String showInfo() {
        return account.showInfo();
    }
}
