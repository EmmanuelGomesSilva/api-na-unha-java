package exception;

public class InvalidTransactionDescriptionException extends BusinessException{
    public InvalidTransactionDescriptionException() {
        super(ErrorCode.INVALID_DESCRIPTION);
    }
}
