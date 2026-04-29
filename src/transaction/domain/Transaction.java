package transaction.domain;

import exception.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class Transaction {

    private final UUID id;

    private final BigDecimal amount;

    private final String description;

    private final TransactionType type;

    private final LocalDate transactionDate;

    private Transaction(UUID id, BigDecimal amount, String description, TransactionType type, LocalDate transactionDate) {
        this.id = id;
        this.amount = amount;
        this.description = description;
        this.type = type;
        this.transactionDate = transactionDate;
    }

    public UUID getId() {
        return id;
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


    public static Transaction create(
            BigDecimal amount,
            String description,
            TransactionType type,
            LocalDate transactionDate
    ) {
        validateAmount(amount);
        validateDescription(description);
        validateType(type);
        validateDate(transactionDate);

        UUID id = UUID.randomUUID();

        return new Transaction(id, amount, description, type, transactionDate);
    }


    public Transaction update(
            String newDescription,
            LocalDate newTransactionDate

    ) {
        validateDescription(newDescription);
        validateDate(newTransactionDate);


        return new Transaction(
                this.id,
                this.amount,
                newDescription,
                this.type,
                newTransactionDate);

    }

    private static void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidTransactionAmountException();
        }
    }

    private static void validateDescription(String description) {
        if (description == null || description.trim().length() < 3) {
            throw new InvalidTransactionDescriptionException();
        }

    }

    private static void validateType(TransactionType type) {
        if (type == null) {
            throw new InvalidTransactionTypeException();
        }
    }

    private static void validateDate(LocalDate transactionDate) {
        if (transactionDate == null || transactionDate.isAfter(LocalDate.now())) {
            throw new InvalidTransactionDateException();
        }
    }
}
