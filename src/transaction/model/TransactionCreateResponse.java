package transaction.model;

import transaction.domain.TransactionType;

import javax.swing.text.DateFormatter;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class TransactionCreateResponse {

    private final UUID id;
    private final BigDecimal amount;
    private final String description;
    private final TransactionType type;
    private final LocalDate transactionDate;

    public TransactionCreateResponse(UUID id, BigDecimal amount, String description, TransactionType type, LocalDate transactionDate) {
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
    public TransactionType getType() {return type;}
    public LocalDate getTransactionDate() {
        return transactionDate;
    }


    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String dataFormatada = transactionDate.format(formatter);
        return "ID: " + id +
                "\nValor: " + amount +
                "\nDescrição: " + description+
                "\nTipo de transação: " + type +
                "\nData da transação: " + dataFormatada +
                "\n--------------------------------------";

    }
}
