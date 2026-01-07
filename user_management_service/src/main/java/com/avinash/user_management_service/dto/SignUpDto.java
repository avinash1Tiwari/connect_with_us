package com.avinash.user_management_service.dto;

import com.avinash.user_management_service.enums.Permission;
import com.avinash.user_management_service.enums.Role;
import lombok.Data;

import java.util.Set;

@Data

public class SignUpDto {

    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private Set<Role> roles;
    private Set<Permission> permissions;

}
