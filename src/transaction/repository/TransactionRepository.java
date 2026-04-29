package transaction.repository;

import transaction.domain.Transaction;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TransactionRepository {

    Transaction save(Transaction transaction);

    List<Transaction> findAll();

    Optional<Transaction> findById(UUID id);

    void delete(UUID id);


}
