package com.cms.service;

public interface JwtService {

    String generateToken(String email, String role);

    String extractEmail(String token);

    boolean isTokenValid(String token);
}