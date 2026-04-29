package transaction.mapper;

import transaction.domain.Transaction;
import transaction.model.TransactionCreateCommand;
import transaction.model.TransactionCreateResponse;

public interface TransactionMapper {

    Transaction toEntity(TransactionCreateCommand command);

    TransactionCreateResponse toCreateResponse(Transaction transaction);
}
