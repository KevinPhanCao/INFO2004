package com.example.backend.constant;

public enum OrganizationStatus {
    AUTHENTICATED("authenticated"),
    UNDER_REVIEW("under review"),
    NOT_AUTHENTICATED("not authenticated"),
    ;

    OrganizationStatus(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static OrganizationStatus of(String code) {
        for (OrganizationStatus value : values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        return null;
    }

    private final String code;
}
