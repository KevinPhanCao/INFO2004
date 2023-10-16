package com.example.backend.constant;

public enum UserActivityLogActionType {
    login("login"),
    page("page"),
    view("view"),
    CRUD("CRUD"),
    signOut("sign out");

    private final String code;

    UserActivityLogActionType(String code){this.code = code;}

    public String getCode() {
        return code;
    }

    public static UserActivityLogActionType of(String code) {
        for (UserActivityLogActionType value : values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        return null;
    }
}
