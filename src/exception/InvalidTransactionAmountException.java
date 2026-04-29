package exception;

public class InvalidTransactionAmountException extends BusinessException{
    public InvalidTransactionAmountException() {
        super(ErrorCode.INVALID_AMOUNT);
    }
}
