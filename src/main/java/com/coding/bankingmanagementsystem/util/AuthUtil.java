package com.coding.bankingmanagementsystem.util;

import com.coding.bankingmanagementsystem.entity.BankUser;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class AuthUtil {

@Value("${BANK_SECRETKEY}")
    private String jwtSecretKey;


    private SecretKey getSecretKey (){
        return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
    }


    public String generateAccessToken(BankUser bankUser) {
return Jwts.builder()
        .subject(bankUser.getUsername())
        .claim("User Id " , bankUser.getId().toString())
        .issuedAt(new Date())
        .expiration(new Date(System.currentTimeMillis() + 1000 *60 *10))
        .signWith(getSecretKey())
        .compact();


    }


    public String getUsernameFromToken(String token) {
                Claims claims =  Jwts.parser()
                        .verifyWith(getSecretKey())
                        .build()
                        .parseSignedClaims(token)
                        .getPayload();
                return claims.getSubject();

    }
}
