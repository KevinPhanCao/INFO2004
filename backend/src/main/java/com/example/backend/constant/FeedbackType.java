package com.example.backend.constant;

public enum FeedbackType {
    ISSUE("issue"),
    SUGGESTION("suggestion"),
    ;

    FeedbackType(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static FeedbackType of(String code) {
        for (FeedbackType value : values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        return null;
    }

    private final String code;
}
