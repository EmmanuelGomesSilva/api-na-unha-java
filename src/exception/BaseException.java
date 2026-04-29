package exception;

public class BaseException extends RuntimeException{

    private final String errorCode;

    public BaseException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode.getError();

    }

    public String getErrorCode() {
        return errorCode;
    }

}
