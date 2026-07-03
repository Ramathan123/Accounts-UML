package happy.accounts;

public class Main {
    public static void main(String[] args) {
        Customer happy = new Customer("Happy Nakato");

        SavingsAccount savings = new SavingsAccount("SAV-301", 750_000, 0.04);
        CurrentAccount current = new CurrentAccount("CUR-302", 200_000, 75_000);

        happy.addAccount(savings);
        happy.addAccount(current);

        savings.deposit(100_000);
        System.out.println("Savings withdraw 80k: " + savings.withdraw(80_000));
        System.out.println("Savings withdraw 900k (rejected): " + savings.withdraw(900_000));
        savings.addInterest();

        System.out.println("Current withdraw 250k (uses overdraft): " + current.withdraw(250_000));

        System.out.println("\n--- Statements ---");
        for (Account account : happy.getAccounts()) {
            System.out.println(account.generateStatement());
        }

        System.out.printf("%nTotal worth for %s: UGX %.2f%n",
                happy.getName(), happy.totalWorth());
    }
}
