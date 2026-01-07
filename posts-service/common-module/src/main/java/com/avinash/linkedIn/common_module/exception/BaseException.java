package com.avinash.linkedIn.common_module.exception;

public class BaseException extends RuntimeException {

    private final String errorCode;

    public BaseException(String errorCode) {
        super(errorCode);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}

