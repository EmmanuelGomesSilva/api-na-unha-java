package exception.handler;

import exception.BusinessException;
import exception.ErrorCode;

public class TransactionNotFoundException extends BusinessException {
    public TransactionNotFoundException() {
        super(ErrorCode.TRANSACTION_NOT_FOUND);
    }
}
