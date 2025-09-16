package banking.accounts;

import banking.interest.InterestStrategy;

public class InvestmentAccount extends Account {
    public InvestmentAccount(String accNo, double initial, InterestStrategy strategy) {
        super(accNo, initial, strategy);
    }

    @Override
    public void deposit(double amount) { balance += amount; }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) balance -= amount;
        else System.out.println("Insufficient funds in Investment");
    }

    @Override
    public void applyFees() {

        double fee = balance * 0.01;
        balance -= fee;
        System.out.println("Management fee applied: " + fee);
    }
}
