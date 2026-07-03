package happy.accounts;

public class SavingsAccount extends Account {
    private double rate;

    public SavingsAccount(String accountNo, double opening, double rate) {
        super(accountNo, opening);
        this.rate = rate;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public void addInterest() {
        balance += balance * rate;
    }

    @Override
    public String generateStatement() {
        return String.format(
                "Savings %s | Balance: UGX %.2f | Interest rate: %.1f%%",
                accountNo, balance, rate * 100);
    }
}
