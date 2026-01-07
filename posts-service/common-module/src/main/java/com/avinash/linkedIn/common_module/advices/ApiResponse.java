package com.avinash.linkedIn.common_module.advices;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ApiResponse<T> {

    ////    @Pattern(regexp = "hh:mm:ss  dd:MM:yyyy")
    @JsonFormat(pattern = "HH:mm:ss dd-MM-yyyy")
    private LocalDateTime timestamp;

    private T data;

    private ApiError error;

    public ApiResponse()
    {
        this.timestamp = LocalDateTime.now();

    }

    public ApiResponse(T data){
        this();
        this.data = data;
    }

    public ApiResponse(ApiError error)
    {
        this();
        this.error = error;
    }
}

