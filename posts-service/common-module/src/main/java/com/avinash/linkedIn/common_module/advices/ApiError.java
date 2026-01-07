package com.avinash.linkedIn.common_module.advices;

import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.util.List;

@Data
@Builder
public class ApiError {

    private String message;
    private String error_code;
    private HttpStatus status;
    List<String> subErrors;
}