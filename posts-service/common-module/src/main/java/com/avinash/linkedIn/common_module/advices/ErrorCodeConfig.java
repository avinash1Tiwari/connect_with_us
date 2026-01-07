package com.avinash.linkedIn.common_module.advices;

import lombok.Data;

@Data
public class ErrorCodeConfig {
    private String message;
    private int status;
    private String code;
}

