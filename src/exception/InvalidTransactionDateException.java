package exception;

public class InvalidTransactionDateException extends BusinessException{
    public InvalidTransactionDateException() {
        super(ErrorCode.INVALID_DATE);
    }
}
