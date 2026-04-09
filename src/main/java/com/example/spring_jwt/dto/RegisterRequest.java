package com.example.spring_jwt.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {

    @NotBlank(message = "User is required")
    @Size(min = 3,max=20,message = "Username must be in between 3 to 20 characters")
    private String username;

    @NotBlank(message = "email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "password is required")
    @Size(min = 8,message = "Password must be atleast 8 characters")
    private String password;


}
