package banking.app;

import banking.accounts.*;
import banking.interest.*;
import banking.transactions.TransactionProcessor;
import banking.security.FraudDetector;

public class Main {
    public static void main(String[] args) {
        Account checking = new CheckingAccount("CHK1001", 500, null);
        Account savings = new SavingsAccount("SAV2001", 1000, new SavingsInterest());
        Account credit = new CreditCardAccount("CC3001", 2000, new CreditCardInterest());
        Account invest = new InvestmentAccount("INV4001", 5000, new InvestmentInterest());

        checking.addOwner("Alice");
        savings.addOwner("Bob");
        credit.addOwner("Alice");
        invest.addOwner("Charlie");
        invest.addAuthorizedUser("Alice");

        TransactionProcessor.deposit(checking, 200);
        TransactionProcessor.withdraw(savings, 150);
        TransactionProcessor.transfer(checking, savings, 100);

        savings.calculateInterest();
        credit.withdraw(500);
        credit.calculateInterest();
        invest.calculateInterest();

        checking.applyFees();
        savings.applyFees();
        credit.applyFees();
        invest.applyFees();

        checking.printStatement();
        savings.printStatement();
        credit.printStatement();
        invest.printStatement();

        // fraud detection
        FraudDetector.detect(checking.getTransactions());
    }
}
