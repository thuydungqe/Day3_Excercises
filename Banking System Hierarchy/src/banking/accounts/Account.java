package banking.accounts;

import banking.transactions.Transaction;
import banking.interest.InterestStrategy;
import java.util.Collections;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    protected String accountNumber;
    protected double balance;
    protected List<String> owners; // joint account
    protected List<String> authorizedUsers;
    protected List<Transaction> transactions;
    protected InterestStrategy interestStrategy;

    public Account(String accountNumber, double initialBalance, InterestStrategy strategy) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.owners = new ArrayList<>();
        this.authorizedUsers = new ArrayList<>();
        this.transactions = new ArrayList<>();
        this.interestStrategy = strategy;
    }


    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }

    public void addOwner(String name) { owners.add(name); }
    public void addAuthorizedUser(String name) { authorizedUsers.add(name); }

    public boolean isUserAllowed(String name) {
        return owners.contains(name) || authorizedUsers.contains(name);
    }

    public void addTransaction(Transaction tx) {
        transactions.add(tx);
    }

    public void printStatement() {
        System.out.println("=== Statement for Account " + accountNumber + " ===");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
        System.out.println("Current balance: " + balance);
    }

    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);
    public abstract void applyFees();
    public void calculateInterest() {
        if (interestStrategy != null) {
            double interest = interestStrategy.calculate(balance);
            balance += interest;
            System.out.println("Interest applied: " + interest);
        }
    }
    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }
}
