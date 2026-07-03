package happy.accounts;

public class CurrentAccount extends Account {
    private double overdraft;

    public CurrentAccount(String accountNo, double opening, double overdraft) {
        super(accountNo, opening);
        this.overdraft = overdraft;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || balance - amount < -overdraft) {
            return false;
        }
        balance -= amount;
        return true;
    }

    @Override
    public String generateStatement() {
        return String.format(
                "Current %s | Balance: UGX %.2f | Overdraft: UGX %.2f",
                accountNo, balance, overdraft);
    }
}
