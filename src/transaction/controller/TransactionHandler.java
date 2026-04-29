package transaction.controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import exception.handler.ApplicationExceptionHandler;
import transaction.domain.TransactionType;
import transaction.model.TransactionCreateCommand;
import transaction.model.TransactionCreateResponse;
import transaction.model.TransactionUpdateCommand;
import transaction.service.TransactionService;
import java.io.IOException;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class TransactionHandler implements HttpHandler {

    private final TransactionService transactionService;

    public TransactionHandler(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {

        var method = exchange.getRequestMethod();
        var path = exchange.getRequestURI().getPath();

        System.out.println("Method: " + method);
        System.out.println("Path: " + path);

        try {

            // GET /transactions
            if ("GET".equals(method) && "/transactions".equals(path)) {
                handleFindAll(exchange);
                return;
            }

            // GET /transactions/{id}
            if ("GET".equals(method) && path.matches("/transactions/[0-9a-fA-F\\-]{36}")) {
                UUID id = UUID.fromString(path.substring("/transactions/".length()));
                handleFindById(exchange, id);
                return;
            }

            // POST /transactions
            if ("POST".equals(method) && "/transactions".equals(path)) {
                var command = parseCreateCommand(exchange);
                handleCreate(exchange, command);
                return;
            }

            // PUT /transactions/{id}
            if ("PUT".equals(method) && path.matches("/transactions/[0-9a-fA-F\\-]{36}")) {
                UUID id = UUID.fromString(path.substring("/transactions/".length()));
                var commandUpdate = parseUpdateCommand(exchange);
                handleUpdate(exchange, id,  commandUpdate);
                return;
            }

            // DELETE /transactions/{id}
            if ("DELETE". equals(method) && path.matches("/transactions/[0-9a-fA-F\\-]{36}")){
                UUID id = UUID.fromString(path.substring("/transactions/".length()));
                handleDelete(exchange, id);
                return;
            }

            sendResponse(exchange, 404, "Rota não encontrada");

        } catch (Exception e) {
            try {
                ApplicationExceptionHandler.handle(exchange, e);
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }
    }

    private void handleFindAll(HttpExchange exchange) throws IOException {
        var transactions = transactionService.findAll();
        sendResponse(exchange, 200, toJsonList(transactions));
    }

    private void handleCreate(HttpExchange exchange, TransactionCreateCommand command) throws Exception {
        var transaction = transactionService.create(command);
        sendResponse(exchange, 201, toJson(transaction));
    }

    private void handleFindById(HttpExchange exchange, UUID id) throws Exception {
        var transaction = transactionService.findById(id);
        sendResponse(exchange, 200, toJson(transaction));
    }

    private void handleUpdate(HttpExchange exchange, UUID id, TransactionUpdateCommand command) throws Exception {
        var transaction = transactionService.update(id, command);
        sendResponse(exchange, 200, toJson(transaction));
    }

    private void handleDelete(HttpExchange exchange, UUID id) throws Exception {
        transactionService.delete(id);
        sendResponse(exchange, 204, "");
    }

    private void sendResponse(HttpExchange exchange, int statusCode, String response) throws IOException {
        var bytes = response.getBytes(StandardCharsets.UTF_8);

        exchange.sendResponseHeaders(statusCode, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.getResponseBody().close();
    }

    private TransactionCreateCommand parseCreateCommand(HttpExchange exchange) throws Exception {
        String body = new String(
                exchange.getRequestBody().readAllBytes(),
                StandardCharsets.UTF_8
        );

        var amount = extractValue(body, "amount");
        var description = extractValue(body, "description");
        var type = extractValue(body, "type");
        var transactionDate = extractValue(body, "transactionDate");

        return new TransactionCreateCommand(
                new BigDecimal(amount),
                description,
                TransactionType.valueOf(type),
                LocalDate.parse(transactionDate)
        );
    }


    private TransactionUpdateCommand parseUpdateCommand(HttpExchange exchange) throws Exception {
        String body = new String(
                exchange.getRequestBody().readAllBytes(),
                StandardCharsets.UTF_8
        );

        var description = extractValue(body, "description");
        var transactionDate = extractValue(body, "transactionDate");

        return new TransactionUpdateCommand(
                description,
                LocalDate.parse(transactionDate)
        );

    }

    private String extractValue(String body, String fieldName) {
        var field = "\"" + fieldName + "\"";

        var startIndex = body.indexOf(field);

        if (startIndex == -1) {
            throw new RuntimeException("Campo obrigatório não informado: " + fieldName);
        }

        var colonIndex = body.indexOf(":", startIndex);
        var commaIndex = body.indexOf(",", colonIndex);

        if (commaIndex == -1) {
            commaIndex = body.indexOf("}", colonIndex);
        }

        return body.substring(colonIndex + 1, commaIndex)
                .replace("\"", "")
                .trim();
    }

    private String toJsonList(List<TransactionCreateResponse> transactions) {

        var json = new StringBuilder("[");

        for (int i = 0; i < transactions.size(); i++) {
            var t = transactions.get(i);

            json.append("{")
                    .append("\"id\":\"").append(t.getId()).append("\",")
                    .append("\"amount\":").append(t.getAmount()).append(",")
                    .append("\"description\":\"").append(t.getDescription()).append("\",")
                    .append("\"type\":\"").append(t.getType()).append("\",")
                    .append("\"transactionDate\":\"").append(t.getTransactionDate()).append("\"")
                    .append("}");

            if (i < transactions.size() - 1) {
                json.append(",");
            }
        }

        json.append("]");

        return json.toString();
    }

    private String toJson(TransactionCreateResponse transaction) {
        return "{"
                + "\"id\":\"" + transaction.getId() + "\","
                + "\"amount\":" + transaction.getAmount() + ","
                + "\"description\":\"" + transaction.getDescription() + "\","
                + "\"type\":\"" + transaction.getType() + "\","
                + "\"transactionDate\":\"" + transaction.getTransactionDate() + "\""
                + "}";
    }
}