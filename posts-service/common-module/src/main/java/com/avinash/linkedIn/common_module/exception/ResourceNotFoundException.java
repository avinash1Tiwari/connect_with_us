package com.avinash.linkedIn.common_module.exception;

public class ResourceNotFoundException extends BaseException {
    public ResourceNotFoundException(String errorCode) {
        super(errorCode);
    }
}