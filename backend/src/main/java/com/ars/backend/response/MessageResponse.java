package com.ars.backend.response;

import java.time.LocalDateTime;

public record MessageResponse(
        Long id,
        String prompt,
        String response,
        LocalDateTime timestamp
)
{}

