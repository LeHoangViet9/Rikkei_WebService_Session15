package com.example.session15.comon.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
@Slf4j
public class JwtTokenProvider {
    @Value("${app.jwt.secret}")
    private String jwtSecret;
    @Value("${app.jwt.access-expiration-ms}")
    private long accessAplication;
    @Value("${app.jwt.refresh-expiration-ms}")
    private long refreshAplication;


    private SecretKey getSigningKey() {
        try {
            byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
            return Keys.hmacShaKeyFor(keyBytes);
        } catch (IllegalArgumentException e) {
            return Keys.hmacShaKeyFor(jwtSecret.getBytes());
        }
    }

    public String generateToken(String username) {
        try {
            SecretKey key = getSigningKey();
            Date now = new Date();

            return Jwts.builder()
                    .subject(username)
                    .signWith(key)
                    .issuedAt(now)
                    .expiration(new Date(now.getTime()+accessAplication))
                    .compact();
        }catch (Exception e){
            throw new RuntimeException("Invalid JWT token",e);
        }
    }

    public boolean validateToken(String token) {
        try {
            SecretKey key = getSigningKey();
            Jwts.parser().verifyWith(key).build().parseClaimsJws(token);
            return true;
        }catch (ExpiredJwtException e){
            log.info("ExpiredJwtException",e);
            throw new RuntimeException("Token hết hạn");
        }catch (UnsupportedJwtException e){
            log.info("UnsupportedJwtException",e);
            throw new RuntimeException("Hệ thống không được xử lí");
        }catch (SignatureException e){
            log.info("SignatureException",e);
            throw new RuntimeException("Sai chữ kí",e);
        }catch (IllegalArgumentException e){
            log.info("IllegalArgumentException",e);
            throw new RuntimeException("Token rỗng");
        }catch (JwtException e){
            log.info("JwtException",e);
            throw new RuntimeException("Lỗi xử lí token");
        }

    }

    public String getUsernameFromToken(String token){
        try {
            SecretKey key= Keys.hmacShaKeyFor(jwtSecret.getBytes());
            return Jwts.parser().verifyWith(key).build().parseClaimsJws(token).getPayload().getSubject();
        }catch (Exception e){
            throw new  RuntimeException("Invalid JWT token",e);
        }
    }


}
