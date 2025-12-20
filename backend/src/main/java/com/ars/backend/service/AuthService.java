package com.ars.backend.service;

import com.ars.backend.request.LoginRequest;
import com.ars.backend.request.RefreshRequest;
import com.ars.backend.request.RegisterRequest;
import com.ars.backend.response.AuthResponse;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
    AuthResponse refresh(RefreshRequest request);
    void logout(String email);
}
