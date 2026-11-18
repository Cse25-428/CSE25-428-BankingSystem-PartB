import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private static int nextId = 1;
    private int transactionId;
    private String transactionType;
    private double amount;
    private String date;

    public Transaction(String transactionType, double amount) {
        this.transactionId = nextId++;
        this.transactionType = transactionType;
        this.amount = amount;
        this.date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    @Override
    public String toString() {
        return "[" + date + "] " + transactionType + ": BWP " + String.format("%.2f", amount);
    }
}