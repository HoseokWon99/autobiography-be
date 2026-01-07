package org.autobiography.auth.service;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.autobiography.auth.options.JwtOptions;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import javax.crypto.SecretKey;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Date;

@Service
public class JwtServiceImpl implements JwtService {
    private final SecretKey secret;
    private final long accessExp;
    private final long refreshExp;
    private final JwtParser parser;

    public JwtServiceImpl(JwtOptions options) {
        this.secret = Keys.hmacShaKeyFor(options.SECRET.getBytes());
        this.accessExp = options.ACCESS_EXP;
        this.refreshExp = options.REFRESH_EXP;

        this.parser = Jwts.parser()
                .verifyWith(this.secret)
                .decryptWith(this.secret)
                .build();
    }

    @Override
    public String generateAccessToken(long userId) {
        return this.generateToken(userId, this.accessExp);
    }

    @Override
    public String generateRefreshToken(long userId) {
        return this.generateToken(userId, this.refreshExp);
    }

    @Override
    public long parseToken(String token) {
        try {
            String sub = this.parser.parseSignedClaims(token)
                    .getPayload()
                    .getSubject();

            return Long.parseLong(sub);
        }
        catch (JwtException | IllegalArgumentException e) {
            throw new HttpClientErrorException(HttpStatus.FORBIDDEN);
        }
    }

    private String generateToken(long userId, long exp) {
        Date now = new Date();
        Date expireAt = new Date(now.getTime() + exp);

        return Jwts.builder()
                .subject(String.valueOf(userId))
                .issuedAt(now)
                .expiration(expireAt)
                .claim("salt", generateSalt())
                .signWith(this.secret)
                .compact();
    }

    private static String generateSalt() {
        byte[] bytes = new byte[16];
        new SecureRandom().nextBytes(bytes);
        return Base64.getEncoder().encodeToString(bytes);
    }
}
