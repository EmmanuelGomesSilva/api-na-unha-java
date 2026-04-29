package exception.handler;

import com.sun.net.httpserver.HttpExchange;
import exception.BusinessException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class ApplicationExceptionHandler {

    public static void handle(HttpExchange exchange, Exception ex) throws IOException {

        var path = exchange.getRequestURI().getPath();

        if (ex instanceof BusinessException business){

            var error = new ErrorResponse(
                    business.getErrorCode(),
                    business.getMessage(),
                    path
            );

            send(exchange, 422, error.toJson());
            return;
        }

        var error = new ErrorResponse(
                "INTERNAL_ERROR",
                "Erro  interno inesperado",
                path
        );

        send(exchange, 500, error.toJson());

    }

    private static void send(HttpExchange exchange, int status, String body) throws IOException {

        var bytes = body.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().add("Content-Type", "application/json");

        exchange.sendResponseHeaders(status, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.getResponseBody().close();
    }

}
