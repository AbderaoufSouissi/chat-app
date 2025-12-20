package com.ars.backend.response;

public record AuthResponse(String accessToken, String refreshToken, String email) {
}

