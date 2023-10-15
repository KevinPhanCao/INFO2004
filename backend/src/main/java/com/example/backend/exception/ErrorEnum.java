package com.example.backend.exception;

public enum ErrorEnum {
    SYSTEM_ERROR(1, "System Error"),
    IMAGE_CODE_NOT_FOUND(2, "Captcha Expired"),
    INCORRECT_IMAGE_CODE(3, "Incorrect Captcha"),
    AUTHENTICATION_FAILED(4, "Authentication Failed"),
    HTTP_UNAUTHORIZED(401, "Unauthorized"),
    HTTP_FORBIDDEN(403, "Forbidden"),
    ;
    private final int code;
    private final String message;

    ErrorEnum(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
