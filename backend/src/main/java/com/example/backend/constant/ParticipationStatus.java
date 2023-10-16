package com.example.backend.constant;

public enum ParticipationStatus {
    PENDING("pending confirmation"),
    CONFIRMED("confirmed"),
    CANCELED("canceled"),
    FINISHED("finished"),
    ;

    ParticipationStatus(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static ParticipationStatus of(String code) {
        for (ParticipationStatus value : values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        return null;
    }

    private final String code;
}
