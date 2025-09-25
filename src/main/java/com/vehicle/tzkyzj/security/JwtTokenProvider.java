package com.vehicle.tzkyzj.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtTokenProvider {

    @Value("${app.jwt.secret:}")
    private String jwtSecret;

    @Value("${app.jwt.expiration:86400000}")
    private int jwtExpirationInMs;

    private SecretKey getSigningKey() {
        try {
            System.out.println("=== JWT密钥处理开始 ===");

            if (jwtSecret == null || jwtSecret.trim().isEmpty()) {
                throw new IllegalArgumentException("JWT密钥未配置");
            }

            String cleanSecret = jwtSecret.trim().replaceAll("\\s+", "");
            System.out.println("清理后密钥: '" + cleanSecret + "'");
            System.out.println("密钥长度: " + cleanSecret.length());

            // 验证Base64格式
            if (!cleanSecret.matches("^[A-Za-z0-9+/]*={0,2}$")) {
                System.err.println("警告: 密钥格式可能不是标准Base64");
            }

            // 补全Base64填充
            while (cleanSecret.length() % 4 != 0) {
                cleanSecret += "=";
            }

            byte[] keyBytes = Base64.getDecoder().decode(cleanSecret);
            System.out.println("Base64解码成功，字节长度: " + keyBytes.length);

            SecretKey key = Keys.hmacShaKeyFor(keyBytes);
            System.out.println("密钥创建成功");
            System.out.println("=== JWT密钥处理完成 ===");

            return key;
        } catch (Exception e) {
            System.err.println("❌ JWT密钥处理失败: " + e.getMessage());

            // 紧急回退方案
            System.err.println("⚠️ 使用紧急生成的密钥");
            return Keys.secretKeyFor(io.jsonwebtoken.SignatureAlgorithm.HS256);
        }
    }

    // 其他方法保持不变...
    public String generateToken(String username) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpirationInMs);

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(getSigningKey())
                .compact();
    }

    public String getUsernameFromToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}