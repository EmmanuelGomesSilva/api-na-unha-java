package transaction.model;

import java.time.LocalDate;

public class TransactionUpdateCommand {

    private final String description;
    private final LocalDate transactionDate;

   public TransactionUpdateCommand(String description, LocalDate transactionDate) {
        this.description = description;
        this.transactionDate = transactionDate;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }
}
