package br.com.security.exception.handler;

import br.com.security.exception.ApiError;
import br.com.security.exception.ResponseNotFoundException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.ArrayList;
import java.util.List;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(ResponseNotFoundException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<ApiError> handlerNotFoundException(ResponseNotFoundException ex, WebRequest request){

        ApiError apiError = new ApiError(
                "Internal Server Error",
                List.of(ex.getMessage() != null ? ex.getMessage() : "unexpected error")
        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(apiError);
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {

        List<String> errors = new ArrayList<>();

        ex.getBindingResult().getFieldErrors().forEach(fieldError -> {
            errors.add(fieldError.getField() + ": " + fieldError.getDefaultMessage());
        });

        ApiError apiError = new ApiError("Error on validation", errors);

        return handleExceptionInternal(
                ex,
                apiError,
                headers,
                HttpStatus.BAD_REQUEST,
                request
        );
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<ApiError> handlerAllGenericException(Exception ex, WebRequest request){

        ApiError apiError = new ApiError(
                "Internal Server Error",
                List.of(ex.getMessage() != null ? ex.getMessage() : "unexpected error")
        );

        return ResponseEntity
                .internalServerError()
                .body(apiError);
    }
}
