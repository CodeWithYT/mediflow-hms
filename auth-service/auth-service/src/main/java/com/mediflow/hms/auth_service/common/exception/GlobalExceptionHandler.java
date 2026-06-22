package com.mediflow.hms.auth_service.common.exception;

import com.mediflow.hms.auth_service.auth.exceptions.AccountStateException;
import com.mediflow.hms.auth_service.auth.exceptions.UserAlreadyExistsException;
import com.mediflow.hms.auth_service.common.response.ErrorResponse;
import com.mediflow.hms.auth_service.security.exceptions.InvalidJwtException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.OffsetDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handelUserAlreadyExistsException(UserAlreadyExistsException ex, HttpServletRequest request) {
        return ErrorResponse.builder().timeStamp(OffsetDateTime.now()).status(HttpStatus.CONFLICT.value()).error(HttpStatus.CONFLICT.getReasonPhrase()).message(ex.getMessage()).path(request.getRequestURI()).build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handelMethodArgumentNotValidException(MethodArgumentNotValidException ex, HttpServletRequest request) {
        String errorMessage = ex.getBindingResult().getFieldErrors().stream().map(error -> error.getField() + ": " + error.getDefaultMessage()).collect(Collectors.joining(", "));
        return ErrorResponse.builder().status(HttpStatus.BAD_REQUEST.value()).error(HttpStatus.BAD_REQUEST.getReasonPhrase()).message(errorMessage).timeStamp(OffsetDateTime.now()).path(request.getRequestURI()).build();
    }

    @ExceptionHandler(InvalidJwtException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ErrorResponse handleInvalidJwtException(InvalidJwtException ex, HttpServletRequest request) {
        return ErrorResponse.builder().timeStamp(OffsetDateTime.now()).error(HttpStatus.UNAUTHORIZED.getReasonPhrase()).status(HttpStatus.UNAUTHORIZED.value()).message(ex.getMessage()).path(request.getRequestURI()).build();
    }

    @ExceptionHandler(AccountStateException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ErrorResponse handleAccountStateException(AccountStateException ex, HttpServletRequest request) {
        String message;
        switch (ex.getStatus()) {
            case DELETED -> message = "Your account was deleted. Restore your account";
            case SUSPENDED -> message = "Your account is suspended. Contact admin";
            case LOCKED -> message = "Your account is temporarily locked";
            default -> message = "Account unavailable";
        }
        return ErrorResponse.builder().timeStamp(OffsetDateTime.now()).error(ex.getStatus().name()).status(HttpStatus.UNAUTHORIZED.value()).message(message).path(request.getRequestURI()).build();
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponse handleException(Exception ex, HttpServletRequest request) {
        return ErrorResponse.builder().timeStamp(OffsetDateTime.now()).message(ex.getMessage()).path(request.getRequestURI()).error(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase()).status(HttpStatus.INTERNAL_SERVER_ERROR.value()).build();
    }
}
