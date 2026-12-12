package pl.wsb.biblioteka.common.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;

import pl.wsb.biblioteka.common.exception.*;

@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail notFound(
            ResourceNotFoundException e) {

        return ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                e.getMessage()
        );
    }

    @ExceptionHandler(LoanConflictException.class)
    public ProblemDetail conflict(
            LoanConflictException e) {

        return ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                e.getMessage()
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail validationError(
            MethodArgumentNotValidException e) {

        return ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Nieprawidlowe dane wejsciowe"
        );
    }
}