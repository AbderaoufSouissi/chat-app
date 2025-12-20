package com.ars.backend.service.impl;

import com.ars.backend.model.User;
import com.ars.backend.repository.UserRepository;
import com.ars.backend.request.LoginRequest;
import com.ars.backend.request.RefreshRequest;
import com.ars.backend.request.RegisterRequest;
import com.ars.backend.response.AuthResponse;
import com.ars.backend.security.JwtUtil;
import com.ars.backend.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new RuntimeException("Email already exists");
        }

        String hashedPassword = passwordEncoder.encode(request.password());
        String refreshToken = jwtUtil.generateRefreshToken(request.email());

        User user = User.builder()
                .email(request.email())
                .passwordHash(hashedPassword)
                .refreshToken(refreshToken)
                .build();

        userRepository.save(user);

        String accessToken = jwtUtil.generateAccessToken(request.email());

        return new AuthResponse(accessToken, refreshToken, request.email());
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid email or password");
        }

        String accessToken = jwtUtil.generateAccessToken(user.getEmail());
        String refreshToken = jwtUtil.generateRefreshToken(user.getEmail());


        user.setRefreshToken(refreshToken);
        userRepository.save(user);

        return new AuthResponse(accessToken, refreshToken, user.getEmail());
    }

    public AuthResponse refresh(RefreshRequest request) {
        String refreshToken = request.refreshToken();


        if (!jwtUtil.validateRefreshToken(refreshToken)) {
            throw new RuntimeException("Invalid or expired refresh token");
        }


        User user = userRepository.findByRefreshToken(refreshToken)
                .orElseThrow(() -> new RuntimeException("Refresh token not found"));


        String email = jwtUtil.extractEmail(refreshToken);
        if (!email.equals(user.getEmail())) {
            throw new RuntimeException("Invalid refresh token");
        }


        String newAccessToken = jwtUtil.generateAccessToken(email);

        return new AuthResponse(newAccessToken, refreshToken, email);
    }

    public void logout(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setRefreshToken(null);
        userRepository.save(user);
    }
}

