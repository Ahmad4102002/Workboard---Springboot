package com.workboard.backend.service;

import com.workboard.backend.dto.LoginRequest;
import com.workboard.backend.dto.LoginResponse;
import com.workboard.backend.entity.User;
import com.workboard.backend.exception.InvalidCredentialsException;
import com.workboard.backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    //db dependency
    // since the model is same so no extra repo interface

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override
    //login will fetch from db using dependency and then
    public LoginResponse login(LoginRequest request){
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(),user.getPassword())){
            throw new InvalidCredentialsException("Invalid email or password");

        }

        String token = jwtService.generateToken(user.getEmail());
        return new LoginResponse(token,"Login Successful");

    }


}
