package com.ykhyyy.springboottemplate.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

/**
 * JWT工具类
 * 使用JJWT 0.12.x版本API
 */
@Component
public class JwtUtil {

    /**
     * 根据密钥字符串生成SecretKey对象
     * JJWT 0.12.x要求使用SecretKey对象进行签名和验证
     *
     * @param secretKey 密钥字符串（至少32字符以满足HS256的256位密钥要求）
     * @return SecretKey对象
     */
    private static SecretKey getSecretKey(String secretKey) {
        byte[] keyBytes = secretKey.getBytes(StandardCharsets.UTF_8);
        return new javax.crypto.spec.SecretKeySpec(keyBytes, "HmacSHA256");
    }

    /**
     * 生成JWT
     * 使用HS256算法
     *
     * @param secretKey  jwt秘钥（至少32字符以满足HS256的256位密钥要求）
     * @param ttlSeconds jwt过期时间（秒）
     * @param claims     设置的信息
     * @return JWT token字符串
     */
    public static String createJWT(String secretKey, long ttlSeconds, Map<String, Object> claims) {
        // 将秒转换为毫秒计算过期时间
        long expMillis = System.currentTimeMillis() + (ttlSeconds * 1000);
        Date exp = new Date(expMillis);

        // 获取SecretKey对象
        SecretKey key = getSecretKey(secretKey);

        // 使用JJWT 0.12.x新版API构建JWT
        return Jwts.builder()
                // 设置自定义claims（私有声明）
                .claims(claims)
                // 设置签发时间
                .issuedAt(new Date())
                // 设置过期时间
                .expiration(exp)
                // 使用SecretKey签名
                .signWith(key, Jwts.SIG.HS256)
                .compact();
    }

    /**
     * Token解密
     *
     * @param secretKey jwt秘钥 此秘钥一定要保留好在服务端，不能暴露出去
     * @param token     加密后的token
     * @return Claims对象，包含token中的信息
     */
    public static Claims parseJWT(String secretKey, String token) {
        // 获取SecretKey对象
        SecretKey key = getSecretKey(secretKey);

        // 使用JJWT 0.12.x新版parser API
        return Jwts.parser()
                // 设置签名验证的秘钥
                .verifyWith(key)
                .build()
                // 解析JWT并获取payload
                .parseSignedClaims(token)
                .getPayload();
    }

    // JWT密钥（实例方法使用）
    private static final String SECRET_KEY = "springBootTemplateSecretKey2024!@#$%^&*()_+";

    /**
     * 从Token中获取用户ID（实例方法）
     */
    public Long getUserId(String token) {
        try {
            // 移除Bearer前缀
            if (token != null && token.startsWith("Bearer ")) {
                token = token.substring(7);
            }
            Claims claims = parseJWT(SECRET_KEY, token);
            Object userId = claims.get("userId");
            if (userId instanceof Integer) {
                return ((Integer) userId).longValue();
            } else if (userId instanceof Long) {
                return (Long) userId;
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 从Token中获取用户名（实例方法）
     */
    public String getUsername(String token) {
        try {
            // 移除Bearer前缀
            if (token != null && token.startsWith("Bearer ")) {
                token = token.substring(7);
            }
            Claims claims = parseJWT(SECRET_KEY, token);
            return (String) claims.get("username");
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 从Token中获取用户角色（实例方法）
     */
    public String getRole(String token) {
        try {
            // 移除Bearer前缀
            if (token != null && token.startsWith("Bearer ")) {
                token = token.substring(7);
            }
            Claims claims = parseJWT(SECRET_KEY, token);
            return (String) claims.get("role");
        } catch (Exception e) {
            return null;
        }
    }

}
