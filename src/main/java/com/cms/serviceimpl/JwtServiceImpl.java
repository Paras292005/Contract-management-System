package com.cms.serviceimpl;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import com.cms.service.JwtService;

@Service
public class JwtServiceImpl implements JwtService {

	@Value("${app.jwt.secret}")
	private String secretKey;
	
	@Value("${app.jwt.expiration}")
	private long jwtExpiration;

	private SecretKey getSigningKey() {
	    return Keys.hmacShaKeyFor(
	        Decoders.BASE64.decode(secretKey)
	    );
	}

    @Override
    public String generateToken(String email, String role) {

        return Jwts.builder()
                .subject(email)
                .claim("role", role)
                .issuedAt(new Date())
                .expiration(
                		new Date(System.currentTimeMillis() + jwtExpiration)
                		)
                .signWith(getSigningKey())
                .compact();
    }

    @Override
    public String extractEmail(String token) {

        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    @Override
    public boolean isTokenValid(String token) {

        try {

            Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token);

            return true;

        } catch (Exception e) {

            return false;
        }
    }
}