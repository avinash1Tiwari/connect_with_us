package com.avinash.user_management_service.dto;


import lombok.Data;

@Data
public class LoginDto {

    private String password;
    private String email;
}
