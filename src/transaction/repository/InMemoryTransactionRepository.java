package transaction.repository;

import exception.handler.TransactionNotFoundException;
import transaction.domain.Transaction;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class InMemoryTransactionRepository implements TransactionRepository {

    private final List<Transaction> transactions = new ArrayList<>();


    @Override
    public Transaction save(Transaction transaction) {

        transactions.removeIf(t -> transaction.getId().equals(t.getId()));

        transactions.add(transaction);
        return transaction;
    }

    @Override
    public List<Transaction> findAll() {
        return new ArrayList<>(transactions);
    }

    @Override
    public Optional<Transaction> findById(UUID id) {
        return transactions.stream()
                .filter(t -> id != null && id.equals(t.getId()))
                .findFirst();
    }

    @Override
    public void delete(UUID id) {
        var transaction = findById(id)
                .orElseThrow(TransactionNotFoundException::new);
        transactions.remove(transaction);
    }

}
