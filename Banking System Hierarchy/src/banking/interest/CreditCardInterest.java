package banking.interest;

public class CreditCardInterest implements InterestStrategy {
    @Override
    public double calculate(double balance) {
        return balance * 0.03; // 3% monthly debt interest
    }
}
