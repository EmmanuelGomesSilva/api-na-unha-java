package transaction.service;

import exception.handler.TransactionNotFoundException;
import transaction.mapper.TransactionMapper;
import transaction.model.TransactionCreateCommand;
import transaction.model.TransactionCreateResponse;
import transaction.model.TransactionUpdateCommand;
import transaction.repository.TransactionRepository;

import java.util.List;
import java.util.UUID;

public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;

    public TransactionServiceImpl(TransactionRepository transactionRepository, TransactionMapper transactionMapper) {
        this.transactionRepository = transactionRepository;
        this.transactionMapper = transactionMapper;
    }


    @Override
    public TransactionCreateResponse create(TransactionCreateCommand command) {

        var transaction = transactionMapper.toEntity(command);
        var savedTransaction = transactionRepository.save(transaction);

        return transactionMapper.toCreateResponse(savedTransaction);

    }

    @Override
    public TransactionCreateResponse findById(UUID id) {

        var transaction = transactionRepository.findById(id)
                .orElseThrow((TransactionNotFoundException::new));

        return transactionMapper.toCreateResponse(transaction);
    }

    @Override
    public List<TransactionCreateResponse> findAll() {

        return transactionRepository.findAll().stream()
                .map(transactionMapper::toCreateResponse)
                .toList();
    }

    @Override
    public TransactionCreateResponse update(UUID id, TransactionUpdateCommand command) {

        var transaction = transactionRepository.findById(id)
                .orElseThrow((TransactionNotFoundException::new));

        var transactionUpdate = transaction.update(
                command.getDescription(),
                command.getTransactionDate()
        );

        var saveUpdate = transactionRepository.save(transactionUpdate);

        return transactionMapper.toCreateResponse(saveUpdate);
    }

    @Override
    public void delete(UUID id) {
     transactionRepository.delete(id);

    }
}
