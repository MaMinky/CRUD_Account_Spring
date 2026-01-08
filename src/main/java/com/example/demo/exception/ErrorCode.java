package com.example.demo.exception;

public enum ErrorCode {
    UNCATEGORIZED(401, "UNCATEGORIZED"),
    USER_EXISTS(1001,"Username already exists"),
    USER_INVALID(1002,"Username must be more than 3 charater"),
    PASSWORD_INVALID(1003,"Password must be more than 6 charater"),
    USER_NOT_EXISTS(1004,"User does not exists"),
    ;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    private int code;
    private String message;

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
