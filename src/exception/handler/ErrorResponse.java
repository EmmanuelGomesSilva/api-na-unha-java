package exception.handler;

import java.time.LocalDateTime;

public class ErrorResponse {
    private final String code;
    private final String message;
    private final LocalDateTime timestamp;
    private final String path;

    public ErrorResponse(String code, String message, String path) {
        this.code = code;
        this.message = message;
        this.timestamp = LocalDateTime.now();
        this.path = path;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getPath() {
        return path;
    }

    public String toJson(){
        return "{"
                + "\"code\":\"" + code + "\","
                + "\"message\":\"" + message + "\","
                + "\"timestamp\":\"" + timestamp + "\","
                + "\"path\":\"" + path + "\""
                + "}";
    }
}
