package com.example.spring_jwt.controller;

import com.example.spring_jwt.dto.AuthResponse;
import com.example.spring_jwt.dto.LoginRequest;
import com.example.spring_jwt.dto.RegisterRequest;
import com.example.spring_jwt.entity.User;
import com.example.spring_jwt.enums.Role;
import com.example.spring_jwt.repository.UserRepository;
import com.example.spring_jwt.service.JwtService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;


    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@Valid @RequestBody RegisterRequest request){

        if(userRepository.existsByUsername(request.getUsername()) || userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("User is already exists");
        }

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                .roles(Set.of(Role.ROLE_USER))
                .build();
        userRepository.save(user);



        return new ResponseEntity<>("User Created Sucessfully", HttpStatus.CREATED);

    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request){

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        User user = (User) authentication.getPrincipal();
        String accessToken = jwtService.generateAccessToken(user);
        AuthResponse authResponse = AuthResponse.builder()
                .accessToken(accessToken)
                .build();

        return new ResponseEntity<>(authResponse, HttpStatus.OK);

    }

}
