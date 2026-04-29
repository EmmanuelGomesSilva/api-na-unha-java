package transaction.model;

import transaction.domain.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TransactionCreateCommand {

    private final BigDecimal amount;
    private final String description;
    private final TransactionType type;
    private final LocalDate transactionDate;

    public TransactionCreateCommand(BigDecimal amount, String description, TransactionType type, LocalDate transactionDate) {
        this.amount = amount;
        this.description = description;
        this.type = type;
        this.transactionDate = transactionDate;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public TransactionType getType() {
        return type;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }
}
