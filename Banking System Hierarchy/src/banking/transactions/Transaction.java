package banking.transactions;

import java.time.LocalDateTime;

public class Transaction {
    public enum Type { DEPOSIT, WITHDRAW, TRANSFER }
    private String id;
    private Type type;
    private double amount;
    private LocalDateTime timestamp;

    public Transaction(String id, Type type, double amount) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "[" + timestamp + "] " + type + " $" + amount;
    }
}
