package banking.transactions;

import banking.accounts.Account;

import java.util.UUID;

public class TransactionProcessor {
    public static void deposit(Account acc, double amt) {
        acc.deposit(amt);
        acc.addTransaction(new Transaction(UUID.randomUUID().toString(), Transaction.Type.DEPOSIT, amt));
    }

    public static void withdraw(Account acc, double amt) {
        acc.withdraw(amt);
        acc.addTransaction(new Transaction(UUID.randomUUID().toString(), Transaction.Type.WITHDRAW, amt));
    }

    public static void transfer(Account from, Account to, double amt) {
        from.withdraw(amt);
        to.deposit(amt);
        from.addTransaction(new Transaction(UUID.randomUUID().toString(), Transaction.Type.TRANSFER, -amt));
        to.addTransaction(new Transaction(UUID.randomUUID().toString(), Transaction.Type.TRANSFER, amt));
    }
}
