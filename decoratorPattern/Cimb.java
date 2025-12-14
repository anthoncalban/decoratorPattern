public class Cimb {
    public static void main(String[] args) {
        SavingsAccount account = new SavingsAccount();
        account.setAccountNumber("1234");
        account.setAccountName("Juan Dela Cruz");
        account.setBalance(10000.0);

        BankAccount[] accounts = {
            account,
            new GSave(account),
            new UpSave(account)
        };

        for (BankAccount acc : accounts) {
            System.out.println(acc.showInfo());
            System.out.println("Account type: " + acc.showAccountType());
            System.out.println("Interest rate: " + acc.getInterestRate());
            System.out.println("New balance: " + acc.computeBalanceWithInterest());
            System.out.println("Benefits: " + acc.showBenefits());
            System.out.println("------------------------------");
        }
    }
}
