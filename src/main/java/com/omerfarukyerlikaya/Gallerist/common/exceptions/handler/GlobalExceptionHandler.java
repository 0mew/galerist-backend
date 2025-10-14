package com.omerfarukyerlikaya.Gallerist.common.exceptions.handler;

import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristAlreadyExistException;
import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristInvalidException;
import com.omerfarukyerlikaya.Gallerist.common.exceptions.GalleristNotFoundException;
import com.omerfarukyerlikaya.Gallerist.common.response.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler  {

    @ExceptionHandler(GalleristAlreadyExistException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<ErrorResponse> handleRmaInvalidExcepiton(final GalleristAlreadyExistException ex){
        log.error(ex.getMessage(),ex);
        ErrorResponse errorResponse = ErrorResponse.failureOf(HttpStatus.CONFLICT, ex.getMessage());
        return new ResponseEntity<>(errorResponse,HttpStatus.CONFLICT);
    }

    @ExceptionHandler(GalleristInvalidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErrorResponse> handleRmaInvalidException(final GalleristAlreadyExistException existException){
        log.error(existException.getMessage(),existException);
        ErrorResponse response=ErrorResponse.failureOf(HttpStatus.BAD_REQUEST,existException.getMessage());
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(GalleristNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<Object> handleResourceNotFoundException(GalleristNotFoundException exception){
        log.error(exception.getMessage(),exception);
        ErrorResponse errorResponse =ErrorResponse.failureOf(HttpStatus.NOT_FOUND,exception.getMessage());
        return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Object> handleIllegalArgumentException(IllegalArgumentException exception){
        log.error(exception.getMessage(),exception);
        ErrorResponse errorResponse=ErrorResponse.failureOf(HttpStatus.BAD_REQUEST,exception.getMessage());
        return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException exception)
    {
        log.error(exception.getMessage(),exception);
        ErrorResponse errorResponse=ErrorResponse.failureOf(HttpStatus.BAD_REQUEST,"Validation falied");
        return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
    }




}
