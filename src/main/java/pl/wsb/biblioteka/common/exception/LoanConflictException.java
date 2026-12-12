package pl.wsb.biblioteka.common.exception;

public class LoanConflictException
        extends RuntimeException {

    public LoanConflictException(String message) {
        super(message);
    }
}