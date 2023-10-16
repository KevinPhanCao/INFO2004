package com.example.backend.exception;

import java.text.MessageFormat;

public class BackendException extends RuntimeException {
    private final int code;
    private final String message;

    public BackendException(ErrorEnum errorEnum, Object... args) {
        this.code = errorEnum.getCode();
        this.message = MessageFormat.format(errorEnum.getMessage(), args);
    }

    public BackendException(Throwable cause, ErrorEnum errorEnum,  Object... args) {
        super(cause);
        this.code = errorEnum.getCode();
        this.message = MessageFormat.format(errorEnum.getMessage(), args);
    }

    public int getCode() {
        return code;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
