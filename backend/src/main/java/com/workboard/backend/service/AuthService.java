package com.workboard.backend.service;

import com.workboard.backend.dto.LoginRequest;
import com.workboard.backend.dto.LoginResponse;

public interface AuthService {
    public LoginResponse login(LoginRequest request);
}
