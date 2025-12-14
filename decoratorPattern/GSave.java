public class GSave implements BankAccount, BankAccountDecorator {
    private BankAccount account;

    public GSave(BankAccount account) {
        this.account = account;
    }

    public void setBankAccount(BankAccount account) {
        this.account = account;
    }

    public String showAccountType() {
        return "GSave";
    }

    public double getInterestRate() {
        return 0.025;
    }

    public double getBalance() {
        return account.getBalance();
    }

    public String showBenefits() {
        return account.showBenefits() + ", GCash Transfer";
    }

    public double computeBalanceWithInterest() {
        return getBalance() + (getBalance() * getInterestRate());
    }

    public String showInfo() {
        return account.showInfo();
    }
}
