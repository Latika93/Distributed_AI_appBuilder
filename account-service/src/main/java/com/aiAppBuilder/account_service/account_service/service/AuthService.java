package com.aiAppBuilder.account_service.account_service.service;

import com.aiAppBuilder.account_service.account_service.dto.auth.AuthResponse;
import com.aiAppBuilder.account_service.account_service.dto.auth.LoginRequest;
import com.aiAppBuilder.account_service.account_service.dto.auth.SignupRequest;

public interface AuthService {
    AuthResponse signup(SignupRequest request);

    AuthResponse login(LoginRequest request);
}
