package com.example.spring_jwt.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginRequest {

    @NotBlank(message = "User is required")
     private String username;

    @NotBlank(message = "email is required")
     private String email;

    @NotBlank(message = "password is required")
     private String password;
}
