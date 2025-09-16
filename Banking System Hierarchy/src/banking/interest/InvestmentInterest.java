package banking.interest;

public class InvestmentInterest implements InterestStrategy {
    @Override
    public double calculate(double balance) {
        return balance * 0.05; // 5% returns
    }
}
