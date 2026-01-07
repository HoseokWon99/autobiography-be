package org.autobiography.auth.service;

public interface JwtService {
    String generateAccessToken(long userId);
    String generateRefreshToken(long userId);
    long parseToken(String token);
}
