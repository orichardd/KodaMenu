package koda.kodamenu.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import koda.kodamenu.models.Shop;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;

@Service
public class JWTService {

    private String secret = "segredo-muito-grande-segredo-muito-grande-123456";

    private Key getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String GenerateToken(Long shopId) {
        return Jwts.builder()
                .setSubject(String.valueOf(shopId))
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000))
                .signWith(Keys.hmacShaKeyFor(secret.getBytes()))
                .compact();
    }

    public Long GetShopId(String token) {
        String subject = Jwts.parser()
                .verifyWith((SecretKey) getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();

        return Long.parseLong(subject);
    }

    public static Shop GetCurrentShop(){
        return (Shop) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();
    }
}