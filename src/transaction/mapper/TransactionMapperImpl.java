package transaction.mapper;

import transaction.domain.Transaction;
import transaction.model.TransactionCreateCommand;
import transaction.model.TransactionCreateResponse;

public class TransactionMapperImpl implements TransactionMapper{
    @Override
    public Transaction toEntity(TransactionCreateCommand command) {

      return Transaction.create(
                command.getAmount(),
                command.getDescription(),
                command.getType(),
                command.getTransactionDate()
        );


    }

    @Override
    public TransactionCreateResponse toCreateResponse(Transaction transaction) {

        return new TransactionCreateResponse(
                transaction.getId(),
                transaction.getAmount(),
                transaction.getDescription(),
                transaction.getType(),
                transaction.getTransactionDate()
        );
    }
}
