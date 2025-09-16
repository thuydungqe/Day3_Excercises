package banking.accounts;

import banking.interest.InterestStrategy;

public class SavingsAccount extends Account {
    private static final double MIN_BALANCE = 100.0;

    public SavingsAccount(String accNo, double initial, InterestStrategy strategy) {
        super(accNo, initial, strategy);
    }

    @Override
    public void deposit(double amount) { balance += amount; }

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) balance -= amount;
        else System.out.println("Cannot go below minimum balance in Savings");
    }

    @Override
    public void applyFees() {
        if (balance < MIN_BALANCE) {
            balance -= 10; // penalty
            System.out.println("Penalty for low balance applied: 10");
        }
    }
}
