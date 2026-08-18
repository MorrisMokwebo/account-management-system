package com.mainstream.accountmanagementsystem.exception.handler;

import com.mainstream.accountmanagementsystem.dto.ApiResponse;
import com.mainstream.accountmanagementsystem.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({
            AccountNotFoundException.class,
            AccountTypeNotFoundException.class,
            AccountTransactionStrategyNotFoundException.class,
            DestinationAccountNotFoundException.class,
            SourceAccountNotFoundException.class,
            TransactionTypeNotFoundException.class,
            UserNotFoundException.class,
            UsernameNotFoundException.class
    })
    public ResponseEntity<ApiResponse<Object>> handleNotFoundException(Exception exception){

        ApiResponse<Object> response =buildApiResponse(HttpStatus.NOT_FOUND,exception);

        return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler({
            ChequeAccountAlreadyExistException.class,
            UserAlreadyExistException.class,
    })
    public ResponseEntity<ApiResponse<Object>> handleAlreadyExistException(Exception exception){
        ApiResponse<Object> response =buildApiResponse(HttpStatus.CONFLICT,exception);
        return new ResponseEntity<>(response,HttpStatus.CONFLICT);
    }

    @ExceptionHandler({
            InsufficientFundException.class,
            InvalidAmountException.class
    })
    public ResponseEntity<ApiResponse<Object>> handleInsufficientFundAndInvalidAmountException(Exception exception){
        ApiResponse<Object> response =buildApiResponse(HttpStatus.BAD_REQUEST,exception);
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGenericException(Exception exception) {
        ApiResponse<Object> response = buildApiResponse(HttpStatus.INTERNAL_SERVER_ERROR, exception);
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    private ApiResponse<Object> buildApiResponse(HttpStatus httpStatus, Exception exception){
        return ApiResponse.builder()
                .timestamp(Instant.now().toString())
                .status(httpStatus.value())
                .success(false)
                .message("An unexpected error occurred")
                .errors(List.of(exception.getMessage()))
                .build();
    }


}
