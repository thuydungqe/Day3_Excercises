package banking.accounts;

import banking.interest.InterestStrategy;

public class CheckingAccount extends Account {
    private static final double MONTHLY_FEE = 5.0;

    public CheckingAccount(String accNo, double initial, InterestStrategy strategy) {
        super(accNo, initial, strategy);
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) balance -= amount;
        else System.out.println("Insufficient funds in Checking account");
    }

    @Override
    public void applyFees() {
        balance -= MONTHLY_FEE;
        System.out.println("Monthly fee applied: " + MONTHLY_FEE);
    }
}
