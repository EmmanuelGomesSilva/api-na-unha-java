package exception;

public class InvalidTransactionTypeException extends BusinessException{
    public InvalidTransactionTypeException() {
        super(ErrorCode.INVALID_TYPE);
    }
}
