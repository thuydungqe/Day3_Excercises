package banking.accounts;

import banking.interest.InterestStrategy;

public class CreditCardAccount extends Account {
    private static final double OVERLIMIT_FEE = 25.0;
    private double creditLimit;

    public CreditCardAccount(String accNo, double limit, InterestStrategy strategy) {
        super(accNo, 0, strategy);
        this.creditLimit = limit;
    }

    @Override
    public void deposit(double amount) {
        balance -= amount; // paying off debt
    }

    @Override
    public void withdraw(double amount) {
        if (balance + amount <= creditLimit) {
            balance += amount; // debt increases
        } else {
            balance += amount + OVERLIMIT_FEE;
            System.out.println("Over limit fee applied: " + OVERLIMIT_FEE);
        }
    }

    @Override
    public void applyFees() {
        if (balance > creditLimit * 0.8) {
            balance += 15; // penalty for high usage
            System.out.println("High usage fee applied: 15");
        }
    }
}
