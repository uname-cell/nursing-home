package com.ykhyyy.springboottemplate.utils;

import io.jsonwebtoken.Claims;

import java.util.HashMap;
import java.util.Map;

/**
 * JWT工具类（简化版）
 */
public class JwtUtils {

    // JWT密钥
    private static final String SECRET_KEY = "springBootTemplateSecretKey2024!@#$%^&*()_+";
    // 过期时间（秒）- 7天
    private static final long EXPIRATION_SECONDS = 604800;

    /**
     * 生成Token
     */
    public static String generateToken(Long userId) {
        return generateToken(userId, null);
    }

    /**
     * 生成Token（包含用户名）
     */
    public static String generateToken(Long userId, String username) {
        return generateToken(userId, username, null);
    }

    /**
     * 生成Token（包含用户名和角色）
     */
    public static String generateToken(Long userId, String username, String role) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userId);
        if (username != null) {
            claims.put("username", username);
        }
        if (role != null) {
            claims.put("role", role);
        }
        return JwtUtil.createJWT(SECRET_KEY, EXPIRATION_SECONDS, claims);
    }

    /**
     * 从Token中获取用户ID
     */
    public static Long getUserIdFromToken(String token) {
        try {
            Claims claims = JwtUtil.parseJWT(SECRET_KEY, token);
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
     * 验证Token是否有效
     */
    public static boolean validateToken(String token) {
        try {
            JwtUtil.parseJWT(SECRET_KEY, token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
