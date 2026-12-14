package com.example.UrlShortner.model;

import java.time.Instant;

public record UrlResponseDto(
        String originalUrl,
        String shortLink,
        Instant expiresAt
) {
}
