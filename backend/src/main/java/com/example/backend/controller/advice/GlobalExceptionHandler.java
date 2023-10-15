package com.example.backend.controller.advice;

import java.sql.SQLException;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.backend.exception.BackendException;
import com.example.backend.exception.ErrorEnum;
import com.example.backend.http.RestResult;

@RestControllerAdvice(basePackages = "com.example.backend.controller")
public class GlobalExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler({AccessDeniedException.class, AuthenticationException.class})
    public RestResult<?> handleException(Exception ex) throws Exception {
        logger.error("", ex);
        throw ex;
    }

    @ExceptionHandler(BackendException.class)
    public RestResult<?> handleException(BackendException ex) throws Exception {
        logger.error("", ex);
        return new RestResult<>(ex.getCode(), ex.getMessage());
    }

    @ExceptionHandler(DataAccessException.class)
    public RestResult<?> handleException(DataAccessException ex) throws Exception {
        logger.error("", ex);
        if (ex.getCause() instanceof SQLException) {
            SQLException se = (SQLException) (ex.getCause());
            return new RestResult<>(ErrorEnum.SYSTEM_ERROR.getCode(), se.getMessage());
        } else {
            return new RestResult<>(ErrorEnum.SYSTEM_ERROR.getCode(), ex.getMessage());
        }
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public RestResult<?> handleException(MethodArgumentNotValidException ex) throws Exception {
        logger.error("", ex);
        String error = ex.getBindingResult().getFieldErrors().stream().map(FieldError::getDefaultMessage).collect(
                Collectors.joining(","));
        return new RestResult<>(-1, error);
    }

    @ExceptionHandler
    public RestResult<?> otherExceptions(Exception ex) throws Exception {
        logger.error("", ex);
        return new RestResult<>(99999999, "Unknown Error");
    }
}
