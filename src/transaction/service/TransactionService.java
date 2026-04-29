package transaction.service;

import transaction.model.TransactionCreateCommand;
import transaction.model.TransactionCreateResponse;
import transaction.model.TransactionUpdateCommand;

import java.util.List;
import java.util.UUID;

public interface TransactionService {

    TransactionCreateResponse create(TransactionCreateCommand command);

    TransactionCreateResponse findById(UUID id);

    List<TransactionCreateResponse> findAll();

    TransactionCreateResponse update(UUID ID,TransactionUpdateCommand command);

    void delete(UUID id);

}
