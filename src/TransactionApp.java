import com.sun.net.httpserver.HttpServer;
import transaction.controller.TransactionHandler;
import transaction.mapper.TransactionMapper;
import transaction.mapper.TransactionMapperImpl;
import transaction.repository.InMemoryTransactionRepository;
import transaction.repository.TransactionRepository;
import transaction.service.TransactionService;
import transaction.service.TransactionServiceImpl;

import java.net.InetSocketAddress;

public class TransactionApp {

    public static void main(String[] args) throws Exception {


        TransactionRepository transactionRepository = new InMemoryTransactionRepository();

        TransactionMapper transactionMapper = new TransactionMapperImpl();

        TransactionService transactionService = new TransactionServiceImpl(transactionRepository, transactionMapper);

        var server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/transactions", new TransactionHandler(transactionService));

        server.start();

        System.out.println("Servidor iniciado em http://localhost:8080");


    }

}

