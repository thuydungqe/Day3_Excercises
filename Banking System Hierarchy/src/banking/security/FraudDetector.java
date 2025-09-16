package banking.security;

import banking.transactions.Transaction;

import java.util.List;

public class FraudDetector {
    public static boolean detect(List<Transaction> history) {
        // Simple rule: too many transactions or big transaction
        if (history.size() > 10) {
            System.out.println("ALERT: Too many transactions, possible fraud!");
            return true;
        }
        for (Transaction t : history) {
            if (t.toString().contains("$10000")) {
                System.out.println("ALERT: Large transaction detected!");
                return true;
            }
        }
        return false;
    }
}
