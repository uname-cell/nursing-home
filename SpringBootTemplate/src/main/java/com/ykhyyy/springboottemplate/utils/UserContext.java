package com.ykhyyy.springboottemplate.utils;

/**
 * 用户上下文工具类
 * 用于存储和获取当前登录用户信息
 */
public class UserContext {

    private static final ThreadLocal<Long> currentUserId = new ThreadLocal<>();

    /**
     * 设置当前用户ID
     */
    public static void setCurrentUserId(Long userId) {
        currentUserId.set(userId);
    }

    /**
     * 获取当前用户ID
     */
    public static Long getCurrentUserId() {
        return currentUserId.get();
    }

    /**
     * 清除当前用户信息
     */
    public static void clear() {
        currentUserId.remove();
    }
}
