package com.example.nsbm_student_hub.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {

    private String username;
    private String password;
    private String role; // ROLE_ADMIN / ROLE_USER
}
