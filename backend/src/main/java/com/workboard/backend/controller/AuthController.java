package com.workboard.backend.controller;

import com.workboard.backend.dto.LoginRequest;
import com.workboard.backend.dto.LoginResponse;
import com.workboard.backend.dto.RegisterRequest;
import com.workboard.backend.dto.RegisterResponse;
import com.workboard.backend.service.AuthService;
import com.workboard.backend.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    // bring a working object of userService impl here
    private final UserService userService;
    private final AuthService authService;

    // now inject
    public AuthController(UserService userService, AuthService authService){

        this.userService = userService;
        this.authService = authService;
    }

    @PostMapping("/register")
    public RegisterResponse res(@Valid @RequestBody RegisterRequest req){
        return userService.registerUser(req);
    }

    @PostMapping("/login")
    public LoginResponse res(@Valid @RequestBody LoginRequest req){
        return authService.login(req);
    }

}

