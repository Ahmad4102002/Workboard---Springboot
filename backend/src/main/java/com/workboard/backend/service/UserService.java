package com.workboard.backend.service;

import com.workboard.backend.dto.RegisterRequest;
import com.workboard.backend.dto.RegisterResponse;

public interface UserService {
    RegisterResponse registerUser(RegisterRequest request);
}
