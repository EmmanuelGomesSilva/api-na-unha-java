package exception;

public enum ErrorCode {

    INVALID_AMOUNT("CFO-FINANCE-001", "Valor da transação é obrigatório e deve ser maior que zero"),
    INVALID_DESCRIPTION("CFO-FINANCE-002", "Descrição é obrigatória e deve ter no mínimo 3 caracteres"),
    INVALID_DATE("CFO-FINANCE-003", "Data da transação não pode ser no futuro"),
    INVALID_TYPE("CFO-FINANCE-004", "Tipo da transação é obrigatório"),
    TRANSACTION_NOT_FOUND("CFO-FINANCE-005", "Transação não encontrada");

    private final String error;
    private final String message;

    ErrorCode(String error, String message) {
        this.error = error;
        this.message = message;
    }

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }
}
